class Book {
    int id;
    String title;
    String author;
    double price;

    Book() {
        id = 0;
        title = "Not Assigned";
        author = "Unknown";
        price = 0;
    }

    Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void show() {
        System.out.println(id + " | " + title + " | " + author + " | Rs. " + price);
    }

    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book(1, "Java Basics", "Neha", 350);
        b1.show();
        b2.show();
    }
}
