public class ShoppingSystem {
    public static void main(String[] args) {
        Electronics laptop = new Electronics(1, "Laptop", 2000, 1, "Asus");
        Clothing shirt = new Clothing(2, "Nike", 250, "M", "White");
        Book book = new Book(3, "Harry Potter", 10, "Rowling", "100");
        System.out.println("Electronics");
        laptop.displayProductDetails();
        laptop.getWarrantyDetails();
        System.out.println("\nClothing");
        shirt.displayProductDetails();
        shirt.checkSizeAvailability();
        System.out.println("\nBook");
        book.displayProductDetails();
        book.getAuthorInfo();
    }
}