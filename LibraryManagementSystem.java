import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;
class Book{
    private String title;
    private String author;
    private String ISBN;
     boolean isAvailable;
    public Book(String title, String author, String ISBN, boolean isAvailable){
        this.title=title;
        this.author=author;
        this.ISBN=ISBN;
        this.isAvailable=isAvailable;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getISBN(){
        return ISBN;
    }
    public boolean getAvailabilityStatus(){
        return isAvailable;
    }
    
}
class Member{
    private String memberId;
    private String memberName;
    public Member(String memberId, String memberName){
        this.memberId=memberId;
        this.memberName=memberName;
    }
    public String getMemberId(){
        return memberId;
    }
    public String getMemberName(){
        return memberName;
    }

}
class Borrowing{
    private Book book;
    private Member member;
    private LocalDate dueDate;
    boolean isReturned;
    public Borrowing(Book book, Member member, LocalDate dueDate){
        this.book=book;
        this.member=member;
        this.dueDate=dueDate;
        this.isReturned=false;
    }
    public Book getBook(){
        return book;

    }
    public Member getMember(){
        return member;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public boolean isReturned(){
        return isReturned;

    }
    public void displayRecord(){
        System.out.println("Book borrowed: "+book.getTitle());
        System.out.println("Book borrowed by: "+member.getMemberName());
        System.out.println("due date: "+dueDate);
    }
}
class Library{
    List<Book> books=new ArrayList<>();
    List<Borrowing> borrowings=new ArrayList<>();
    public void addBook(Book book){
        books.add(book);
    }
    public Borrowing borrowBook(Book book, Member member){
        if(book==null || !book.getAvailabilityStatus()){
            System.out.println("Book is not available for borrowing");
            return null;
        }
        book.isAvailable=false;
        LocalDate dueDate=LocalDate.now().plusDays(7);
        Borrowing currborrowing= new Borrowing(book, member, dueDate);
        borrowings.add(currborrowing);
        return currborrowing;
        
    }
    public void returnBooks(Book book, Member member){
        if(book==null){
           System.out.println("Error");
        }
        for(Borrowing borrowing: borrowings){
            if(!borrowing.isReturned() && borrowing.getBook().getISBN().equals(book.getISBN()) && borrowing.getMember().getMemberId().equals(member.getMemberId())){
                borrowing.getBook().isAvailable=true;
                borrowing.isReturned=true;
                System.out.println(book.getTitle()+" returned by "+member.getMemberName());
                System.out.println(book.getTitle()+" returned by "+member.getMemberName());
                return;
            }
        }

    }
}
public class LibraryManagementSystem{
    public static void main(String[] args) {
        Library lib=new Library();
        Book b1=new Book("The Alchemist","Paullo coelho", "1111", true);
        Book b2=new Book("1984","George Orwell", "2222", true);
        lib.addBook(b1);
        lib.addBook(b2);
        Member m1=new Member("M101", "john");
         Member m2=new Member("M102", "alice");
         Borrowing johnBorrowing=lib.borrowBook(b1, m1);
         if(johnBorrowing!=null){
            johnBorrowing.displayRecord();
         }
        lib.returnBooks(b1, m1);
    }
}