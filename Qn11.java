package week1workshop;

public class Qn11 {

class Book {

    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
}

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Java Basics", "John", 2024);

        System.out.println(book1);
    }
}

}
