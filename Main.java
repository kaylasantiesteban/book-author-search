public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Mike", "mJones@somewhere.com", 'm');
        Book book1 = new Book("Java for Beginners", author1, 39.99);

        System.out.println("Author Info: " + author1.print());
        System.out.println("Book Info: " + book1.print());
    }
}

