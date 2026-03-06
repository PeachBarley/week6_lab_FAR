class Member extends Person {
    public Member(String name, int id, int age) {
        super(name, id, age);
    }
    public void borrowBook(String bookName) {
        System.out.println(name + " borrowed: " + bookName);
    }
    public void returnBook(String bookName) {
        System.out.println(name + " returned: " + bookName);
    }
    public void viewBorrowedBooks() {
        System.out.println(name + " is viewing borrowed books");
    }
}