package librarymanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentDAO {

	    public static void addStudent(String name,String course){
	        try{
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(
	                "INSERT INTO students(name,course) VALUES(?,?)");
	            ps.setString(1,name);
	            ps.setString(2,course);
	            ps.executeUpdate();
	            System.out.println("✅ Student Registered!");
	        }catch(Exception e){e.printStackTrace();}
	    }

	    public static void viewStudents(){
	        try{
	            Connection con = DBConnection.getConnection();
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery("SELECT * FROM students");
	            System.out.println("\nID | Name | Course");
	            while(rs.next()){
	                System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getString(3));
	            }
	        }catch(Exception e){e.printStackTrace();}
	    }

}
