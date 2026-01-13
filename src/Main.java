//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import config.DBConnection;
import service.LibraryService;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) throws Exception{
            new LibraryService().start();
    }

//    public static void main(String[] args) {
//        try {
//            Connection con = DBConnection.getConnection();
//            System.out.println("Database connected successfully!");
//            con.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
}