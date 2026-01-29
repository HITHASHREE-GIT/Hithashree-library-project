package librarymanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class BookDAO {

	    public static void addBook(String title,String author){
	        try{
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(
	                "INSERT INTO books(title,author,available) VALUES(?,?,true)");
	            ps.setString(1,title);
	            ps.setString(2,author);
	            ps.executeUpdate();
	            System.out.println("✅ Book Added!");
	        }catch(Exception e){e.printStackTrace();}
	    }

	    public static void viewBooks(){
	        try{
	            Connection con = DBConnection.getConnection();
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery("SELECT * FROM books");
	            System.out.println("\nID | Title | Author | Available");
	            while(rs.next()){
	                System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "+
	                                   rs.getString(3)+" | "+rs.getBoolean(4));
	            }
	        }catch(Exception e){e.printStackTrace();}
	    }

	    public static boolean isAvailable(int bookId){
	        try{
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(
	                "SELECT available FROM books WHERE book_id=?");
	            ps.setInt(1,bookId);
	            ResultSet rs = ps.executeQuery();
	            if(rs.next()) return rs.getBoolean(1);
	        }catch(Exception e){e.printStackTrace();}
	        return false;
	    }

	    public static void updateAvailability(int bookId, boolean status){
	        try{
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(
	                "UPDATE books SET available=? WHERE book_id=?");
	            ps.setBoolean(1,status);
	            ps.setInt(2,bookId);
	            ps.executeUpdate();
	        }catch(Exception e){e.printStackTrace();}
	    }

}
