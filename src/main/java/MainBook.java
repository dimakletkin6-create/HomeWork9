import java.util.LinkedList;

public class MainBook {

    public static void main(String[] args) {

        LinkedList<Book> books = new LinkedList<>();


        Book b1 = new Book("Stephen King", 500, 19.99);
        Book b2 = new Book("J.K. Rowling", 450, 24.99);
        Book b3 = new Book("George Orwell", 328, 14.99);
        Book b4 = new Book("J.R.R. Tolkien", 1178, 29.99);
        Book b5 = new Book("Agatha Christie", 300, 12.99);
        Book b6 = new Book("Arthur Conan Doyle", 250, 11.99);
        Book b7 = new Book("Ernest Hemingway", 400, 18.99);
        Book b8 = new Book("Jack London", 280, 13.99);
        Book b9 = new Book("Mark Twain", 350, 15.99);
        Book b10 = new Book("Leo Tolstoy", 1225, 34.99);

        books.add(b1);
        books.add(b2);
        books.add(b3);
        books.add(b4);
        books.add(b5);
        books.add(b6);
        books.add(b7);
        books.add(b8);
        books.add(b9);
        books.add(b10);

        printBooksList(books);


    }

    public static void printBooksList(LinkedList<Book> books) {

        for (Book book : books) {
            System.out.println(book);
        }


    }


}
