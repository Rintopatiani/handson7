
import java.time.LocalDate;
import java.time.Period;

public class ConstructorPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Constructors
         *
         * Tujuan:
         * - Memahami default constructor vs custom constructor.
         * - Menerapkan constructor overloading & chaining.
         * - Menggunakan keyword this.
         * - Melihat urutan inisialisasi object.
         */

        // ===== DEFAULT VS CUSTOM CONSTRUCTOR =====
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Default constructor otomatis tersedia jika tidak kita buat sendiri
        SimpleClass s1 = new SimpleClass();
        System.out.println("Object SimpleClass dibuat dengan default constructor.");

        // ===== CONSTRUCTOR OVERLOADING =====
        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        Product p1 = new Product("P001", "Laptop Asus ROG", "Gaming Laptop", 18500000, "Elektronik", 10, "Asus Indonesia");
        Product p2 = new Product("P002", "Headphone Sony", 950000);
        Product p3 = new Product(p1); // copy constructor
        Product p4 = new Product(); // default constructor

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();
        p4.displayProductInfo();

        // Update stok dan diskon
        p1.updateStock(5);
        p2.applyDiscount(10);

        System.out.println("\nSetelah perubahan:");
        p1.displayProductInfo();
        p2.displayProductInfo();

        // ===== KEYWORD THIS =====
        System.out.println("\n=== KEYWORD THIS ===");

        Product demo = new Product("P005", "Mouse Logitech", "Wireless Mouse", 250000, "Aksesoris", 20, "Logitech");
        demo.applyDiscount(20);

        // Keyword this digunakan di constructor dan method untuk referensi object saat ini
        demo.displayProductInfo();

        // ===== CONSTRUCTOR CHAINING =====
        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        Employee e1 = new Employee("E001", "Rinto", "Ani", "IT", "Programmer", 7000000, LocalDate.of(2022, 5, 10));
        Employee e2 = new Employee("E002", "Sarah", "Oktaviani");
        Employee e3 = new Employee("E003", "Daniel", "Manalu", "HR");

        e1.getEmployeeInfo();
        e2.getEmployeeInfo();
        e3.getEmployeeInfo();

        e1.giveRaise(10);
        System.out.println("\nSetelah kenaikan gaji:");
        e1.getEmployeeInfo();

        // ===== INITIALIZATION ORDER =====
        System.out.println("\n=== INITIALIZATION ORDER ===");
        InitializationDemo demoInit = new InitializationDemo();
    }
}

// ===== CLASS SIMPLECLASS =====
class SimpleClass {
    // Tanpa custom constructor → Java otomatis buat default constructor kosong
}

// ===== CLASS PRODUCT =====
class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private String category;
    private int inStock;
    private String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        this(productId, name, "Tidak ada deskripsi", price, "Umum", 0, "Unknown Supplier");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId, other.name, other.description, other.price, other.category, other.inStock, other.supplier);
    }

    // Constructor 4: Default constructor
    public Product() {
        this("N/A", "Produk Default", "Belum diatur", 0.0, "Umum", 0, "Unknown");
    }

    // Methods
    public void displayProductInfo() {
        System.out.println("[" + productId + "] " + name + " | " + category +
                " | Rp" + price + " | Stok: " + inStock + " | Supplier: " + supplier);
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("📦 Stok " + name + " bertambah " + quantity + " unit.");
    }

    public void applyDiscount(double percentage) {
        this.price -= price * (percentage / 100);
        System.out.println("💸 Diskon " + percentage + "% diterapkan pada " + name);
    }

    public boolean isAvailable() {
        return inStock > 0;
    }
}

// ===== CLASS EMPLOYEE (Constructor Chaining) =====
class Employee {
    private String employeeId;
    private String firstName;
    private String lastName;
    private String department;
    private String position;
    private double salary;
    private LocalDate hireDate;

    // Constructor 1: Full
    public Employee(String employeeId, String firstName, String lastName, String department,
                    String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Constructor 2: Minimal info (chaining ke constructor 1)
    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "Umum", "Staf", 4000000, LocalDate.now());
    }

    // Constructor 3: Dengan department (chaining)
    public Employee(String employeeId, String firstName, String lastName, String department) {
        this(employeeId, firstName, lastName, department, "Staf", 4500000, LocalDate.now());
    }

    // Methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int calculateYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    public void giveRaise(double percentage) {
        this.salary += this.salary * (percentage / 100);
        System.out.println("🎉 Gaji " + getFullName() + " naik sebesar " + percentage + "%!");
    }

    public void getEmployeeInfo() {
        System.out.println("[" + employeeId + "] " + getFullName() +
                " | Dept: " + department + " | Posisi: " + position +
                " | Gaji: Rp" + salary + " | Lama kerja: " + calculateYearsOfService() + " tahun");
    }
}

// ===== CLASS INITIALIZATION DEMO =====
class InitializationDemo {
    // Instance variable initialization
    private String message = "Langkah 1: Inisialisasi variabel instance";
    private int value = initializeValue();

    public InitializationDemo() {
        System.out.println(message);
        System.out.println("Langkah 3: Constructor dipanggil.");
    }

    private int initializeValue() {
        System.out.println("Langkah 2: Method inisialisasi variabel dipanggil.");
        return 100;
    }
}

