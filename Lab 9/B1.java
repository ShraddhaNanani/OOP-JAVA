/*
    Declare a class called book having author_name as private data member. Extend book 
class to have two sub classes called book_publication & paper_publication. Each of 
these classes have private member called title. Write a complete program to show 
usage of dynamic method dispatch (dynamic polymorphism) to display book or paper 
publications of given author. 
*/

import java.util.Scanner;

class Book {
    private String author_name;

    Book(String author_name) {
        this.author_name = author_name;
    }
    void display(){
        System.out.println("Author Name: "+author_name);
    }
}

class Book_Publication extends Book {
    private String title;

    Book_Publication(String author_name, String title) {
        super(author_name);
        this.title = title;
    }

    void display(){
        super.display();
        System.out.println("Book Title: "+title);
    }
}

class Paper_Publication extends Book {
    private String title;

    Paper_Publication(String author_name, String title) {
        super(author_name);
        this.title = title;
    }
    void display(){
        super.display();
        System.out.println("Paper Title: "+title);
    }
}

public class B1{
    public static void main(String[] arge){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Author Name: ");
        String author_name = sc.nextLine();
        System.out.println("Enter Book Title: ");
        String book_title = sc.nextLine();
        Book_Publication book = new Book_Publication(author_name, book_title);

        System.out.println("Enter Paper Title: ");
        String paper_title = sc.nextLine();
        Paper_Publication paper = new Paper_Publication(author_name, paper_title);

        System.out.println("Enter Choice (1-Book, 2-Paper): ");
        int choice = sc.nextInt();

        switch(choice){
            case 1:
                book.display();
                break;
            case 2:
                paper.display();
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}
