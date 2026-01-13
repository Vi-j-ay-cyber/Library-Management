package service;
import dao.BookDAO;
import java.util.*;

public class LibraryService {
    BookDAO book=new BookDAO();
    public void start()throws Exception{
        Scanner sc =new Scanner(System.in);
        while(true){
            System.out.println("1.Add Book 2.list boohs 3.exit");
int ch=sc.nextInt();
sc.nextLine();
if(ch==1){
    System.out.println("title:");
    String t=sc.nextLine();
    System.out.println("author:");
    String a=sc.nextLine();
            book.addBook(t,a);

}
else if(ch==2)book.listBooks();
else break;
        }
    }
}

