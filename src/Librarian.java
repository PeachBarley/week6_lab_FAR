class Librarian extends Person {
    public Librarian(String name, int id, int age) {
        super(name, id, age);
    }
    public void addBook(String bookName) {
        System.out.println("Librarian added: " + bookName);
    }
    public void removeBook(String bookName) {
        System.out.println("Librarian removed: " + bookName);
    }
    public void issueBook(String bookName, String memberName) {
        System.out.println(bookName + " issued to " + memberName);
    }
}