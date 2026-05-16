class Book{
    private String Auther_name;

    public Book(String Auther_name){
        this.Auther_name = Auther_name;
    }

    public String getAuthor_Name() {
        return this.Auther_name;
    }

    public void display() {
        System.out.println("Main Book Class");
        System.out.println("Author Name : " + this.Auther_name);
    }
}


class Book_publication extends Book {
    private String title;

    public Book_publication(String author_name, String title) {
        super(author_name);
        this.title = title;
    }

    public void display() {
        System.out.println("Book_publication");
        System.out.println("Author Name : " + getAuthor_Name());
        System.out.println("Title  : " + this.title);
    }
}

class Paper_publication extends Book {
    private String title;

    public Paper_publication(String author_name, String title) {
        super(author_name);
        this.title = title;
    }

    public void display() {
        System.out.println("Paper_publication");
        System.out.println("Author Name : " + getAuthor_Name());
        System.out.println("Title  : " + this.title);
    }
}
public class A {
    
}
