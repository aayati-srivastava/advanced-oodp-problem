class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Same reference
        if (obj == null || getClass() != obj.getClass()) return false; // Check type
        Book other = (Book) obj;
        return this.title.equals(other.title) && this.author.equals(other.author);
    }
}

public class LabDemo {
    public static void main(String[] args) {
        Book book1 = new Book("Java Programming", "John Doe");
        Book book2 = new Book("Java Programming", "John Doe");
        Book book3 = book1; // Same reference as book1

        System.out.println(book1 == book2);         // false (different references)
        System.out.println(book1.equals(book2));    // true (same content)
        System.out.println(book1 == book3);         // true (same reference)
        System.out.println(book1.equals(book3));    // true (same content and reference)
    }
}
