import java.util.Scanner;

class Book{
    int isbn;
    String title;

    Book(int isbn,String title){
        this.isbn = isbn;
        this.title = title;
    }

    void display(){
        System.out.println();
        System.out.println("ISBN number = "+isbn);
        System.out.println("Title = "+title);
    }
}

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ISBN number = ");
        int isbn = sc.nextInt();

        System.out.println("Enter title = ");
        String title = sc.next();

        Book b1 = new Book(isbn, title);
        b1.display();
        
    }
}
