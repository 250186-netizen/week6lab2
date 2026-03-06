import java.util.ArrayList;
import java.util.List;

class Product {
    protected String productID;
    protected String name;
    protected double price;

    public Product(String productID, String name, double price) {
        this.productID = productID;
        this.name      = name;
        this.price     = price;
    }

    public void displayProductDetails() {
        System.out.println("  Product ID : " + productID);
        System.out.println("  Name       : " + name);
        System.out.printf ("  Price      : $%.2f%n", price);
    }
}

class Electronics extends Product {

    private String brand;
    private int    warrantyMonths;

    public Electronics(String productID, String name, double price,
                       String brand, int warrantyMonths) {
        super(productID, name, price);
        this.brand          = brand;
        this.warrantyMonths = warrantyMonths;
    }

    public void getWarrantyDetails() {
        int years  = warrantyMonths / 12;
        int months = warrantyMonths % 12;

        System.out.println(" Warranty Details for \"" + name + "\":");
        System.out.println("              Brand   : " + brand);
        if (years > 0 && months > 0) {
            System.out.println("              Warranty: " + years + " year(s) and "
                    + months + " month(s)");
        } else if (years > 0) {
            System.out.println("              Warranty: " + years + " year(s)");
        } else {
            System.out.println("              Warranty: " + months + " month(s)");
        }
        System.out.println("              Coverage: Manufacturing defects, hardware failure");
    }

    public String getBrand()          { return brand; }
    public int    getWarrantyMonths() { return warrantyMonths; }

    @Override
    public void displayProductDetails() {
        System.out.println("\n=== Electronics Product ===");
        super.displayProductDetails();
        System.out.println("  Brand      : " + brand);
        System.out.println("  Warranty   : " + warrantyMonths + " month(s)");
    }
}


class Clothing extends Product {

    private String       size;
    private String       color;
    private List<String> availableSizes;

    public Clothing(String productID, String name, double price,
                    String size, String color, List<String> availableSizes) {
        super(productID, name, price);
        this.size           = size;
        this.color          = color;
        this.availableSizes = availableSizes;
    }

    public void checkSizeAvailability(String requestedSize) {
        System.out.println(" Size Availability for \"" + name + "\":");
        System.out.println("              Requested Size : " + requestedSize.toUpperCase());
        if (availableSizes.contains(requestedSize.toUpperCase())) {
            System.out.println("              Status         :  Available");
        } else {
            System.out.println("              Status         :  Out of Stock");
            System.out.println("              Available Sizes: " + availableSizes);
        }
    }

    public void showAllSizes() {
        System.out.println(" All sizes for \"" + name + "\": "
                + availableSizes);
    }

    public String getSize()  { return size; }
    public String getColor() { return color; }

    @Override
    public void displayProductDetails() {
        System.out.println("\n=== Clothing Product ===");
        super.displayProductDetails();
        System.out.println("  Size       : " + size);
        System.out.println("  Color      : " + color);
        System.out.println("  Available  : " + availableSizes);
    }
}

class Book extends Product {

    private String author;
    private String isbn;
    private String genre;
    private int    pages;

    public Book(String productID, String name, double price,
                String author, String isbn, String genre, int pages) {
        super(productID, name, price);
        this.author = author;
        this.isbn   = isbn;
        this.genre  = genre;
        this.pages  = pages;
    }

    public void getAuthorInfo() {
        System.out.println("[Book]        📚 Author Info for \"" + name + "\":");
        System.out.println("              Author : " + author);
        System.out.println("              ISBN   : " + isbn);
        System.out.println("              Genre  : " + genre);
        System.out.println("              Pages  : " + pages);
    }

    public String getAuthor() { return author; }
    public String getIsbn()   { return isbn; }

    @Override
    public void displayProductDetails() {
        System.out.println("\n=== Book Product ===");
        super.displayProductDetails();
        System.out.println("  Author     : " + author);
        System.out.println("  ISBN       : " + isbn);
        System.out.println("  Genre      : " + genre);
        System.out.println("  Pages      : " + pages);
    }
}

class ShoppingCart {

    private String        customerName;
    private List<Product> items = new ArrayList<>();

    public ShoppingCart(String customerName) {
        this.customerName = customerName;
    }

    public void addProduct(Product p) {
        items.add(p);
        System.out.println(" Added to cart  : \"" + p.name
                + "\"  ($" + String.format("%.2f", p.price) + ")");
    }

    public void removeProduct(String productID) {
        boolean removed = items.removeIf(p -> p.productID.equals(productID));
        if (removed)
            System.out.println(" Removed from cart: ID " + productID);
        else
            System.out.println(" Product not found: ID " + productID);
    }

    public void viewCart() {
        System.out.println("   🛒 Shopping Cart — " + customerName);
        if (items.isEmpty()) {
            System.out.println("   (cart is empty)");
        } else {
            double total = 0;
            for (Product p : items) {
                System.out.printf("   %-25s $%8.2f%n", p.name, p.price);
                total += p.price;
            }
            System.out.println("╠══════════════════════════════════════╣");
            System.out.printf("   %-25s $%8.2f%n", "TOTAL", total);
        }
        System.out.println("╚══════════════════════════════════════╝");
    }

    public double getTotal() {
        return items.stream().mapToDouble(p -> p.price).sum();
    }
}


public class OnlineShoppingSystem {

    public static void main(String[] args) {

        Electronics laptop = new Electronics(
                "ELC-001", "Dell XPS 15 Laptop", 1299.99, "Dell", 24);
        Electronics phone  = new Electronics(
                "ELC-002", "Samsung Galaxy S24", 899.99, "Samsung", 12);
        Electronics headphones = new Electronics(
                "ELC-003", "Sony WH-1000XM5", 349.99, "Sony", 18);

        List<String> tShirtSizes  = List.of("XS","S","M","L","XL","XXL");
        List<String> jacketSizes  = List.of("S","M","L","XL");

        Clothing tShirt = new Clothing(
                "CLT-001", "Classic Cotton T-Shirt", 29.99,
                "M", "Navy Blue", tShirtSizes);
        Clothing jacket = new Clothing(
                "CLT-002", "Winter Puffer Jacket", 119.99,
                "L", "Black", jacketSizes);

        Book book1 = new Book(
                "BKS-001", "Clean Code", 45.99,
                "Robert C. Martin", "978-0132350884", "Technology", 431);
        Book book2 = new Book(
                "BKS-002", "The Pragmatic Programmer", 49.99,
                "Andrew Hunt & David Thomas", "978-0135957059", "Technology", 352);
        Book book3 = new Book(
                "BKS-003", "Atomic Habits", 18.99,
                "James Clear", "978-0735211292", "Self-Help", 320);

        System.out.println("         PRODUCT CATALOG");

        laptop.displayProductDetails();
        phone.displayProductDetails();
        headphones.displayProductDetails();
        tShirt.displayProductDetails();
        jacket.displayProductDetails();
        book1.displayProductDetails();
        book2.displayProductDetails();
        book3.displayProductDetails();


        System.out.println("         WARRANTY INFORMATION");
        laptop.getWarrantyDetails();
        System.out.println();
        phone.getWarrantyDetails();
        System.out.println();
        headphones.getWarrantyDetails();

        System.out.println("         SIZE AVAILABILITY CHECK");
        tShirt.checkSizeAvailability("M");
        System.out.println();
        tShirt.checkSizeAvailability("XXXL");
        System.out.println();
        jacket.checkSizeAvailability("L");
        System.out.println();
        jacket.showAllSizes();

        System.out.println("         BOOK & AUTHOR DETAILS");
        book1.getAuthorInfo();
        System.out.println();
        book2.getAuthorInfo();
        System.out.println();
        book3.getAuthorInfo();

        System.out.println("         SHOPPING CART DEMO");
        ShoppingCart cart = new ShoppingCart("Alice");
        cart.addProduct(laptop);
        cart.addProduct(tShirt);
        cart.addProduct(book1);
        cart.addProduct(book3);
        cart.addProduct(headphones);
        cart.removeProduct("CLT-001");
        cart.removeProduct("ELC-999");
        cart.viewCart();

        System.out.println("     FULL INVENTORY (Polymorphism)");
        Product[] inventory = { laptop, phone, headphones, tShirt, jacket,
                book1, book2, book3 };
        System.out.printf("%-30s %-12s %10s%n", "Product Name", "ID", "Price");
        System.out.println("─".repeat(55));
        double grandTotal = 0;
        for (Product p : inventory) {
            System.out.printf("%-30s %-12s $%9.2f%n", p.name, p.productID, p.price);
            grandTotal += p.price;
        }
        System.out.println("─".repeat(55));
        System.out.printf("%-30s %-12s $%9.2f%n", "GRAND TOTAL INVENTORY VALUE", "",
                grandTotal);
    }
}