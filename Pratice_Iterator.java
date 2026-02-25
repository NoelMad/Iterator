import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Random;

public class Pratice_Iterator {

    // ============================================
    // BASIC LAB: Iterator Fundamentals
    // ============================================
    
    public static void task1_BasicIterator() {
        System.out.println("=== Task 1: Basic Iterator ===");
        
        // Create ArrayList with 10 random integers (1-100)
        ArrayList<Integer> numbers = new ArrayList<>();
        Random random = new Random();
        
        for (int i = 0; i < 10; i++) {
            numbers.add(random.nextInt(100) + 1);
        }
        
        // Print all elements using Iterator
        System.out.println("Original list:");
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
        
        // Remove all even numbers using Iterator
        Iterator<Integer> removeIt = numbers.iterator();
        while (removeIt.hasNext()) {
            int num = removeIt.next();
            if (num % 2 == 0) {
                removeIt.remove();
            }
        }
        
        // Print remaining list
        System.out.println("After removing even numbers:");
        Iterator<Integer> finalIt = numbers.iterator();
        while (finalIt.hasNext()) {
            System.out.print(finalIt.next() + " ");
        }
        System.out.println();
    }
    
    /**
     * Task 2: ListIterator
     */
    public static void task2_ListIterator() {
        System.out.println("\n=== Task 2: ListIterator ===");
        
        // Create LinkedList with student names
        LinkedList<String> names = new LinkedList<>();
        
        names.add("Alex");
        names.add("Maria");
        names.add("Andrew");
        names.add("John");
        names.add("Alice");
        
        // Print all names forward
        System.out.println("Forward:");
        ListIterator<String> listIt = names.listIterator();
        while (listIt.hasNext()) {
            System.out.println(listIt.next());
        }
        
        // Print all names backward
        System.out.println("\nBackward:");
        while (listIt.hasPrevious()) {
            System.out.println(listIt.previous());
        }
        
        // Replace names starting with "A"
        ListIterator<String> replaceIt = names.listIterator();
        while (replaceIt.hasNext()) {
            String name = replaceIt.next();
            if (name.startsWith("A")) {
                replaceIt.set("A-Student");
            }
        }
        
        // Print final list
        System.out.println("\nFinal List:");
        for (String name : names) {
            System.out.println(name);
        }
    }
    
    // ============================================
    // IN-DEPTH LAB: Custom Iterator
    // ============================================
    
    static class Book {
        private String title;
        private String author;
        private int pages;
        
        // Constructor
        public Book(String title, String author, int pages) {
            this.title = title;
            this.author = author;
            this.pages = pages;
        }
        
        // Getters
        public String getTitle() {
            return title;
        }
        
        public String getAuthor() {
            return author;
        }
        
        public int getPages() {
            return pages;
        }
        
        // toString
        @Override
        public String toString() {
            return title + " by " + author + " (" + pages + " pages)";
        }
    }
    
    static class BookShelf implements Iterable<Book> {
        private ArrayList<Book> books;
        
        public BookShelf() {
            this.books = new ArrayList<>();
        }
        
        public void addBook(Book book) {
            books.add(book);
        }
        
        // Standard iterator
        @Override
        public Iterator<Book> iterator() {
            return books.iterator();
        }
        
        // Iterator filtered by author
        public Iterator<Book> iterator(String author) {
            ArrayList<Book> filtered = new ArrayList<>();
            for (Book b : books) {
                if (b.getAuthor().equals(author)) {
                    filtered.add(b);
                }
            }
            return filtered.iterator();
        }
        
        // Iterator filtered by minimum pages
        public Iterator<Book> iterator(int minPages) {
            ArrayList<Book> filtered = new ArrayList<>();
            for (Book b : books) {
                if (b.getPages() >= minPages) {
                    filtered.add(b);
                }
            }
            return filtered.iterator();
        }
    }
    
    public static void task3_CustomIterator() {
        System.out.println("\n=== Task 3: Custom Iterator ===");
        
        BookShelf shelf = new BookShelf();
        
        // Add books
        shelf.addBook(new Book("Java Basics", "Smith", 250));
        shelf.addBook(new Book("Data Structures", "Johnson", 400));
        shelf.addBook(new Book("Algorithms", "Smith", 350));
        shelf.addBook(new Book("Web Development", "Brown", 200));
        
        // Iterate all books
        System.out.println("All Books:");
        for (Book book : shelf) {
            System.out.println(book);
        }
        
        // Iterate books by specific author
        System.out.println("\nBooks by Smith:");
        Iterator<Book> authorIt = shelf.iterator("Smith");
        while (authorIt.hasNext()) {
            System.out.println(authorIt.next());
        }
        
        // Iterate books with pages >= threshold
        System.out.println("\nBooks with 300+ pages:");
        Iterator<Book> pageIt = shelf.iterator(300);
        while (pageIt.hasNext()) {
            System.out.println(pageIt.next());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Lab 2: Iterator Fundamentals\n");
        
        task1_BasicIterator();
        task2_ListIterator();
        task3_CustomIterator();
    }
}