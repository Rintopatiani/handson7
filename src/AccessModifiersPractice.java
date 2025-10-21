public class AccessModifiersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Access Modifiers & Encapsulation
         *
         * Tujuan:
         * - Memahami bahaya public variables.
         * - Mengimplementasikan encapsulation (private + getter/setter).
         * - Mengenal berbagai access modifiers.
         * - Menerapkan best practice getter/setter.
         */

        // ===== MASALAH DENGAN PUBLIC VARIABLES =====
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        BadExample bad = new BadExample("Rinto", 22, 5000000, "rinto@gmail.com");
        System.out.println("Data sebelum diubah:");
        bad.showInfo();

        // Data bisa dirusak dari luar (tidak aman)
        bad.age = -99;
        bad.salary = 0;
        bad.email = "bukan_email_valid";
        System.out.println("\nSetelah data dirusak dari luar:");
        bad.showInfo();

        // ===== ENCAPSULATION SOLUTION =====
        System.out.println("\n=== ENCAPSULATION SOLUTION ===");

        GoodExample good = new GoodExample("Sarah", 25, 8000000, "sarah@gmail.com");
        good.showInfo();

        // Setter melindungi data
        System.out.println("\nMenguji validasi setter:");
        good.setAge(15); // invalid
        good.setEmail("salah_format");
        good.setSalary(-5000);
        good.setName("");

        System.out.println("\nData setelah validasi:");
        good.showInfo();

        // ===== ACCESS MODIFIER COMBINATIONS =====
        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");

        AccessModifierDemo demo = new AccessModifierDemo();
        demo.testAccess(); // akses dari dalam class

        System.out.println("\nAkses dari luar class:");
        System.out.println("Public field: " + demo.publicField);
        demo.publicMethod(); // hanya public yang bisa diakses langsung

        // ===== GETTER/SETTER BEST PRACTICES =====
        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");

        BankAccountSecure account = new BankAccountSecure("1234567890", 1000000, "1234");
        account.deposit(500000);
        account.withdraw(200000, "1234");
        account.checkBalance("1234");

        account.changePin("1234", "5678");
        account.withdraw(100000, "5678");
        account.checkBalance("5678");
    }
}

// ===== CLASS BAD EXAMPLE =====
class BadExample {
    // Semua variables public — tidak aman
    public String name;
    public int age;
    public double salary;
    public String email;

    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }

    public void showInfo() {
        System.out.println("Nama: " + name + " | Umur: " + age + " | Gaji: Rp" + salary + " | Email: " + email);
    }
}

// ===== CLASS GOOD EXAMPLE =====
class GoodExample {
    // Private variables (data dilindungi)
    private String name;
    private int age;
    private double salary;
    private String email;

    // Constructor
    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getter dan Setter dengan validasi
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Nama tidak boleh kosong.");
        } else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 17 || age > 65) {
            System.out.println("❌ Umur harus antara 17-65 tahun.");
        } else {
            this.age = age;
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("❌ Gaji harus lebih besar dari 0.");
        } else {
            this.salary = salary;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!validateEmail(email)) {
            System.out.println("❌ Format email tidak valid.");
        } else {
            this.email = email;
        }
    }

    // Business methods
    private boolean validateEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        return salary * 0.1;
    }

    public void showInfo() {
        System.out.println("Nama: " + name + " | Umur: " + age + " | Gaji: Rp" + salary +
                " | Pajak: Rp" + calculateTax() + " | Email: " + email);
    }
}

// ===== CLASS BANKACCOUNTSECURE =====
class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked = false;

    public BankAccountSecure(String accountNumber, double balance, String pin) {
        if (accountNumber == null || accountNumber.length() < 5)
            throw new IllegalArgumentException("Nomor akun tidak valid.");
        if (balance < 0)
            throw new IllegalArgumentException("Saldo awal tidak boleh negatif.");
        if (pin == null || pin.length() != 4)
            throw new IllegalArgumentException("PIN harus 4 digit.");

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountStatus() {
        return isLocked ? "Terkunci" : "Aktif";
    }

    public void deposit(double amount) {
        if (isValidAmount(amount)) {
            balance += amount;
            System.out.println("✅ Deposit Rp" + amount + " berhasil.");
        } else {
            System.out.println("❌ Jumlah tidak valid untuk deposit.");
        }
    }

    public void withdraw(double amount, String pin) {
        if (!validatePin(pin)) {
            System.out.println("❌ PIN salah! Akun dikunci.");
            lockAccount();
            return;
        }

        if (isLocked) {
            System.out.println("❌ Akun terkunci. Tidak bisa melakukan transaksi.");
            return;
        }

        if (!isValidAmount(amount) || amount > balance) {
            System.out.println("❌ Penarikan gagal. Saldo tidak cukup atau jumlah tidak valid.");
            return;
        }

        balance -= amount;
        System.out.println("💸 Penarikan Rp" + amount + " berhasil.");
    }

    public void checkBalance(String pin) {
        if (validatePin(pin)) {
            System.out.println("💰 Saldo saat ini: Rp" + balance);
        } else {
            System.out.println("❌ PIN salah. Tidak bisa melihat saldo.");
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (!validatePin(oldPin)) {
            System.out.println("❌ PIN lama salah. Tidak bisa mengganti PIN.");
            return;
        }

        if (newPin == null || newPin.length() != 4) {
            System.out.println("❌ PIN baru harus 4 digit.");
            return;
        }

        this.pin = newPin;
        System.out.println("✅ PIN berhasil diganti.");
    }

    // Private helper methods
    private boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    private void lockAccount() {
        isLocked = true;
    }

    private boolean isValidAmount(double amount) {
        return amount > 0;
    }
}

// ===== CLASS ACCESSMODIFIERDEMO =====
class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    // Test akses dalam class
    public void testAccess() {
        System.out.println("Private: " + privateField);
        System.out.println("Protected: " + protectedField);
        System.out.println("Default: " + defaultField);
        System.out.println("Public: " + publicField);

        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
    }
}
