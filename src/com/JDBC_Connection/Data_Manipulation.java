package com.JDBC_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Data_Manipulation {
	public static void main(String[] args) throws SQLException{
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/selenium_test_base", "root",
				"Coforge@123456");
		 Statement smt=con.createStatement();
		
		 String s1="INSERT INTO book_detl values (11,'SQL','S1','Ashwani','Coforge','S','2025',390.0000)";
		 smt.execute(s1);
		 String s2="INSERT INTO book_detl values (12,'MYSQL','S2','Ashutosh','Coforge','S','2025',400.0000)";
		 smt.execute(s2);
		 String s3="INSERT INTO book_detl values (13,'Selenium','S3','Gaurav','Coforge','S','2026',450.0000)";
		 smt.execute(s3);
		 String s4="INSERT INTO book_detl values (14,'seleniumJars','S4','Kavya','Coforge','S','2026',500.0000)";
		 smt.execute(s4);
		 String s5="INSERT INTO book_detl values (15,'Jframe','S5','Manika','Coforge','S','2026',550.0000)";
		 smt.execute(s5);
		 String s6="INSERT INTO book_detl values (16,'JMeter','S6','Gauravb','Coforge','S','2026',300.0000)";
		 smt.execute(s6);
		 String s7="INSERT INTO book_detl values (17,'Manual','S7','Pavitra','Coforge','S','2025',350.0000)";
		 smt.execute(s7);
		 String s8="INSERT INTO book_detl values (18,'Java','S8','Anurag','Coforge','S','2024',450.0000)";
		 smt.execute(s8);
		 String s9="INSERT INTO book_detl values (19,'sells','S9','Gautum','Coforge','S','2024',350.0000)";
		 smt.execute(s9);
		 String s10="INSERT INTO book_detl values (20,'java1','S10','Mehul','Coforge','S','2025',350.0000)";
		 smt.execute(s10);
		 
	con.close();
	
	}
}
