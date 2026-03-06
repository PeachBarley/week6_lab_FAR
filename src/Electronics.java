class Electronics extends Product {
    private int warranty;
    private String brand;
    public Electronics(int productID, String name, double price, int warranty, String brand) {
        super(productID, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }
    public void getWarrantyDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warranty + " months");
    }
}