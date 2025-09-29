package cba;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Random;

public class DBops {
	private int generateAccNo()
	{
		Random random = new Random();
		int[] prefixes = {192, 256, 812};
		int suffix = random.nextInt(99999);
		int prefix = prefixes[random.nextInt(2)];
		int ans = (prefix * 100000) + suffix;
		return ans;
	}
	public String login(String accNo, String password)
	{
		String result = "0";
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/cbabank";
			String username = "root";
			String dbPass = "8408819904";
			
			Connection conn = DriverManager.getConnection(url, username, dbPass);
			
			String query = "SELECT * FROM users";
			Statement stm = conn.createStatement();
			ResultSet rs = stm.executeQuery(query);
			while(rs.next())
			{
				int data = rs.getInt(3);
				String d1 = Integer.toString(data);
				String d2 = rs.getString(4);
				if(accNo.equals(d1) && password.equals(d2))
				{
					result = d1;
					break;
				}
			}
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return result;
	}
	
	public boolean validateName(String name)
	{
		if(name.trim().length() > 0)
		{
			return true;
		}
		return false;
	}
	public boolean validateMobile(String mobile)
	{
		String m = mobile.trim();
		int n = m.length();
		if(n != 10)
		{
			return false;
		}
		for(int i=0; i<n; i++)
		{
			char c = m.charAt(i);
			if(c >= '0' && c <= '9') {}
			else { return false; }
		}
		return true;
	}
	public boolean validatePassword(String password)
	{
		String p = password.trim();
		if(p.length() < 4 || p.contains(" ")) { return false; }
		return true;
	}
	public int validateData(String name, String mobile, String password)
	{
		int code = 0;
		if(!validateName(name)) code = 1;
		else if(!validateMobile(mobile)) code = 2;
		else if(!validatePassword(password)) code = 3;
		return code;
	}
	public String signup(String name, String mobile, String password)
	{
		String accountNo = "";
		if(validateData(name, mobile, password) == 1)
		{
			return "Invalid Name";
		}
		else if(validateData(name, mobile, password) == 2)
		{
			return "Invalid Mobile Number";
		}
		else if(validateData(name, mobile, password) == 3)
		{
			return "Invalid Password";
		}
		boolean status = false;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/cbabank";
			String username = "root";
			String dbPass = "8408819904";
			
			Connection conn = DriverManager.getConnection(url, username, dbPass);
			
			String query = "INSERT INTO users VALUES (?, ?, ?, ?, 0)";
			PreparedStatement pstm = conn.prepareStatement(query);
			
			int accNo = 0;
			boolean uniqueAccNoNotFound = true;
			while(uniqueAccNoNotFound)
			{
				accNo = generateAccNo();
				String fetchQuery = "SELECT accNo FROM users WHERE accNo = ?";
				PreparedStatement fetch = conn.prepareStatement(fetchQuery);
				fetch.setInt(1, accNo);
				ResultSet fetchResult = fetch.executeQuery();
				
				if(!fetchResult.next())
				{
					uniqueAccNoNotFound = false;
				}
			}

			accountNo = Integer.toString(accNo);
			pstm.setString(1, name);
			pstm.setString(2, mobile);
			pstm.setInt(3, accNo);
			pstm.setString(4, password);
			int rowsAffected = pstm.executeUpdate();
			if(rowsAffected > 0)
			{
				status = true;
			}
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		if(status) return accountNo;
		return "Unknown Error";
	}
	
	public int getBalance(Connection conn, int accNo)
	{
		int balance = 0;
		try
		{
			String query1 = "SELECT balance FROM users WHERE accNo = ?";
			PreparedStatement pstm = conn.prepareStatement(query1);
			pstm.setInt(1, accNo);
			ResultSet data = pstm.executeQuery();
			while(data.next())
			{
				balance = data.getInt(1);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return balance;
	}
	
	public int withdraw(String accNo, int amount)
	{
		if(amount <= 0)
		{
			return 3;
		}
		int statusCode = 0;
		int balance = 0;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/cbabank";
			String username = "root";
			String dbPass = "8408819904";
			Connection conn = DriverManager.getConnection(url, username, dbPass);
			
			int accountNo = Integer.parseInt(accNo);
			
			balance = getBalance(conn, accountNo);
			
			if(amount > balance)
			{
				return 2;
			}
			else
			{
				balance = balance - amount;
				String query2 = "UPDATE users SET balance = ? WHERE accNo = ?";
				PreparedStatement upd = conn.prepareStatement(query2);
				upd.setInt(1, balance);
				upd.setInt(2, accountNo);
				int rowsAffected = upd.executeUpdate();
				if(rowsAffected > 0)
				{
					statusCode = 1;
				}
			}
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return statusCode;
	}
	
	public int deposit(String accNo, int amount)
	{
		if(amount <= 0)
		{
			return 2;
		}
		int statusCode = 0;
		int balance = 0;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/cbabank";
			String username = "root";
			String dbPass = "8408819904";
			
			Connection conn = DriverManager.getConnection(url, username, dbPass);
			
			int accountNo = Integer.parseInt(accNo);
			
			balance = getBalance(conn, accountNo);
			
			balance = balance + amount;
			String query2 = "UPDATE users SET balance = ? WHERE accNo = ?";
			PreparedStatement upd = conn.prepareStatement(query2);
			upd.setInt(1, balance);
			upd.setInt(2, accountNo);
			int rowsAffected = upd.executeUpdate();
			if(rowsAffected > 0)
			{
				statusCode = 1;
			}
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return statusCode;
	}
	
	public Account getData(String accNo)
	{
		Account ans = null;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/cbabank";
			String username = "root";
			String dbPass = "8408819904";
			Connection conn = DriverManager.getConnection(url, username, dbPass);
			
			int accountNo = Integer.parseInt(accNo);
			
			String query1 = "SELECT name, mobile, balance FROM users WHERE accNo = ?";
			PreparedStatement pstm = conn.prepareStatement(query1);
			pstm.setInt(1, accountNo);
			ResultSet rs = pstm.executeQuery();
			
			if(rs.next())
			{
				String name = rs.getString(1);
				String mobile = rs.getString(2);
				int balance = rs.getInt(3);
				ans = new Account(name, mobile, balance);
			}
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return ans;
	}
	
}
