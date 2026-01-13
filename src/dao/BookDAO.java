package dao;
import java.sql.*;
import config.DBConnection;

public class BookDAO {
    public void addBook(String title,String author)throws Exception{
        String sql="INSERT INTO books(title,author)VALUES(?,?)";
        Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setString(1,title);
        ps.setString(2,author);
        ps.executeUpdate();
    }
public void listBooks()throws Exception{
        Connection con=DBConnection.getConnection();
        ResultSet rs=con.createStatement().executeQuery("SELECT *FROM books");
        while(rs.next()){
            System.out.println(rs.getInt(1)+"|"+rs.getString(2)+"| "+rs.getBoolean(4));
        }
}
}
