public class LibrarySystem {
    public static void main(String[] args) {
        Librarian librarian = new Librarian("Abbos", 250045, 29);
        Member member = new Member("Asilbek", 250093, 19);
        Guest guest = new Guest("Islom", 250094, 19);
        System.out.println("Librarian");
        librarian.displayInfo();
        librarian.addBook("Utkan kunlar");
        librarian.issueBook("Utkan kunlar", "Asilbek");
        System.out.println("\nMember");
        member.displayInfo();
        member.borrowBook("Utkan kunlar");
        member.viewBorrowedBooks();
        member.returnBook("Utkan kunlar");
        System.out.println("\n" + "Guest");
        guest.displayInfo();
        guest.viewCatalog();
    }
}
