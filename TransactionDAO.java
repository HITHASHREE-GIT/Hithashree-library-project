package librarymanagementsystem;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class TransactionDAO {

	    public static void issueBook(int bookId,int studentId){
	        try{
	            if(!BookDAO.isAvailable(bookId)){
	                System.out.println("❌ Book Not Available");
	                return;
	            }

	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(
	                "INSERT INTO transactions(book_id,student_id,issue_date,status) VALUES(?,?,?,?)");
	            ps.setInt(1,bookId);
	            ps.setInt(2,studentId);
	            ps.setDate(3,Date.valueOf(LocalDate.now()));
	            ps.setString(4,"ISSUED");
	            ps.executeUpdate();

	            BookDAO.updateAvailability(bookId,false);
	            System.out.println("📚 Book Issued Successfully!");
	        }catch(Exception e){e.printStackTrace();}
	    }

	    public static void returnBook(int bookId){
	        try{
	            Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(
	                "UPDATE transactions SET return_date=?, status=? WHERE book_id=? AND status='ISSUED'");
	            ps.setDate(1,Date.valueOf(LocalDate.now()));
	            ps.setString(2,"RETURNED");
	            ps.setInt(3,bookId);
	            ps.executeUpdate();

	            BookDAO.updateAvailability(bookId,true);
	            System.out.println("🔄 Book Returned Successfully!");
	        }catch(Exception e){e.printStackTrace();}
	    }

}
