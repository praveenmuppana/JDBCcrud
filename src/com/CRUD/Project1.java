package com.CRUD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Project1 {

	public static void main(String[] args) {
		String c="com.mysql.cj.jdbc.Driver";
//		create(c,"employee");
//		insertData(c,"employee", 1;
//		updateData(c,"employee");
//		deleteData(c,"employee");
		ReadData(c,"employee");
	}
	public static void create(String c,String TableName) {
		try {
			Class.forName(c);
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","1234");
			Statement st = con.createStatement();
			int rowsEffected= st.executeUpdate("CREATE TABLE "+TableName+"(ID INT,NAME VARCHAR(30),LOCATION VARCHAR(20),DEPARTMENT VARCHAR(20),SALARY INT)");
			System.out.println("Table created successfully");
			System.out.println(rowsEffected+" Rows Effected");
			st.close();
			con.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public static void insertData(String c,String TName,int insCount) {
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName(c);
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","1234");
			PreparedStatement pst=con.prepareStatement("INSERT INTO "+TName+" VALUES(?,?,?,?,?)");
			int rowsEffected = 0;
			while(insCount>0) {
				System.out.println("ID:");
				int id=sc.nextInt();
				sc.nextLine();
				pst.setInt(1, id);
				System.out.println("NAME:");
				String name=sc.nextLine();
				pst.setString(2, name);	
				System.out.println("LOCATION:");
				String loc=sc.nextLine();
				pst.setString(3, loc);;
				System.out.println("DEPARTMENT:");
				String dep=sc.nextLine();
				pst.setString(4, dep);
				System.out.println("SALARY:");
				int sal=sc.nextInt();
				pst.setInt(5, sal);
				rowsEffected+=pst.executeUpdate();
				System.out.println("Values Inserted Successfully");
				insCount--;
			}
			System.out.println(rowsEffected);
			pst.close();
			con.close();
			sc.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void ReadData(String c,String TName) {
			try {
				Class.forName(c);
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","1234");
				PreparedStatement pst=con.prepareStatement("SELECT * FROM "+TName);
				ResultSet rs=pst.executeQuery();
				System.out.printf("%-5s | %-15s | %-15s | %-20s | %-10s%n","ID","E-Name",
						"E-City","E-Department","E-Salary");
				System.out.println();
				while(rs.next()) {
					System.out.printf("%-5d | %-15s | %-15s | %-20s | %-10d%n",rs.getInt(1),rs.getString(2),
							rs.getString(3),rs.getString(4),rs.getInt(5));
				}
				rs.close();
				pst.close();
				con.close();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
	}
	public static void updateData(String c,String TName) {
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName(c);
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","1234");
			System.out.println("Enter column name:");
			String colName=sc.nextLine();
			PreparedStatement pst=con.prepareStatement("UPDATE "+TName+" SET "+colName+"=? WHERE ID=?");
			System.out.println("Enter Updated value:");
			String upVal=sc.nextLine();
			pst.setString(1, upVal);
			System.out.println("Enter ID of the value where to update:");
			int id=sc.nextInt();
			pst.setInt(2, id);
			int rowsEffected=pst.executeUpdate();
			System.out.println(rowsEffected+"Rows Effected");
			pst.close();
			con.close();
			sc.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void deleteData(String c,String TName) {
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName(c);
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","1234");
			PreparedStatement pst=con.prepareStatement("DELETE FROM "+TName+" WHERE ID=?");
			System.out.println("Enter ID of the Record");
			pst.setInt(1, sc.nextInt());
			int rowsEffected=pst.executeUpdate();
			System.out.println(rowsEffected+" Deleted successfully");
			pst.close();
			con.close();
			sc.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
