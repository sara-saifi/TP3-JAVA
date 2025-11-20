import java.util.*;

class Book {
    private String isbn;
    private String title;
    private String author;

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return isbn + " - " + title + " (" + author + ")";
    }
}

class Member {
    private String id;
    private String name;
    private String email;

    Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return id + " - " + name + " (" + email + ")";
    }
}

class LibraryService {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book b) { books.add(b); }
    public void addMember(Member m) { members.add(m); }

    public List<Book> getBooks() { return books; }
    public List<Member> getMembers() { return members; }
}

class Main {
    public static void main(String[] args) {

        LibraryService service = new LibraryService();

        service.addBook(new Book("111", "Java", "John"));
        service.addBook(new Book("222", "Patterns", "Gamma"));

        service.addMember(new Member("1", "Alice", "alice@mail.com"));
        service.addMember(new Member("2", "sara", "ss@mail.com"));

        System.out.println(service.getBooks());
        System.out.println(service.getMembers());
    }
}
