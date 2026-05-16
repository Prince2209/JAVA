class Book {
    private String authorName;

    public Book(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void display() {
        System.out.println("Author: " + authorName);
    }
}

class BookPublication extends Book {
    private String title;

    public BookPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    public void display() {
        System.out.println("Book Publication");
        System.out.println("Author: " + getAuthorName());
        System.out.println("Title: " + title);
    }
}

class PaperPublication extends Book {
    private String title;

    public PaperPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    public void display() {
        System.out.println("Paper Publication");
        System.out.println("Author: " + getAuthorName());
        System.out.println("Title: " + title);
    }
}

public class Book2 {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Please provide the required arguments: <Author Name> <Type> <Title>");
            System.out.println("Type: 'book' or 'paper'");
            return;
        }

        String authorName = args[0];
        String type = args[1];
        String title = args[2];

        Book publication;

        if (type.equalsIgnoreCase("book")) {
            publication = new BookPublication(authorName, title);
        } else if (type.equalsIgnoreCase("paper")) {
            publication = new PaperPublication(authorName, title);
        } else {
            System.out.println("Invalid type! Use 'book' or 'paper'.");
            return;
        }

        publication.display();
    }
}
