import java.util.*;
import java.text.SimpleDateFormat;

public class InstanceMembersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Instance Variables & Methods
         * Tujuan:
         * - Memahami cara kerja instance variables & methods.
         * - Menunjukkan perbedaan antar object (setiap object punya datanya sendiri).
         * - Memahami interaksi antar object (transfer, transaksi, dll).
         */

        // ===== INSTANCE VARIABLES BASICS =====
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Membuat beberapa rekening bank
        BankAccount acc1 = new BankAccount("Rinto Pati Ani", "Savings", 1500000);
        BankAccount acc2 = new BankAccount("Sarah Oktaviani", "Checking", 500000);
        BankAccount acc3 = new BankAccount("Daniel Manalu", "Savings", 2500000);

        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Transaksi per account (bukti bahwa datanya terpisah)
        acc1.deposit(500000);
        acc2.withdraw(200000);
        acc3.calculateInterest(5.0);

        System.out.println("\nSetelah transaksi masing-masing:");
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // ===== INSTANCE METHODS ADVANCED =====
        System.out.println("\n=== INSTANCE METHODS ADVANCED ===");

        acc1.printStatement();
        acc2.printStatement();

        // ===== METHOD INTERACTION =====
        System.out.println("\n=== METHOD INTERACTION ===");

        acc1.activateAccount()
                .deposit(250000)
                .withdraw(100000)
                .displayBalance(); // contoh method chaining

        // ===== OBJECT COLLABORATION =====
        System.out.println("\n=== OBJECT COLLABORATION ===");

        // Transfer uang antar account
        acc1.transfer(acc2, 300000);
        acc1.displayBalance();
        acc2.displayBalance();

        // Menampilkan history transaksi
        acc1.printStatement();
        acc2.printStatement();

        // Demonstrasi customer dengan banyak account
        Customer cust1 = new Customer("C001", "Rinto Pati Ani", "08123456789", "rinto@example.com");
        cust1.addAccount(acc1);
        cust1.addAccount(acc3);

        System.out.println("\n=== DATA CUSTOMER ===");
        cust1.displayCustomerInfo();
    }
}

// ===== CLASS BANKACCOUNT =====
class BankAccount {
    private static int nextAccountNumber = 1001;
    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;
    private boolean isActive;
    private List<Transaction> history = new ArrayList<>();

    // Constructor utama
    public BankAccount(String name, String type, double initialBalance) {
        this.accountNumber = "ACC" + nextAccountNumber++;
        this.accountHolderName = name;
        this.accountType = type;
        this.balance = initialBalance;
        this.isActive = true;
        history.add(new Transaction("OPEN", initialBalance, "Akun baru dibuat."));
    }

    // Constructor tanpa saldo awal
    public BankAccount(String name, String type) {
        this(name, type, 0.0);
    }

    // Deposit
    public BankAccount deposit(double amount) {
        if (!isActive) {
            System.out.println("⚠ Akun tidak aktif!");
            return this;
        }
        if (amount > 0) {
            balance += amount;
            history.add(new Transaction("DEPOSIT", amount, "Setoran tunai"));
            System.out.println("✅ " + accountHolderName + " menyetor Rp" + amount);
        }
        return this;
    }

    // Withdraw
    public BankAccount withdraw(double amount) {
        if (!isActive) {
            System.out.println("⚠ Akun tidak aktif!");
            return this;
        }
        if (canWithdraw(amount)) {
            balance -= amount;
            history.add(new Transaction("WITHDRAW", amount, "Penarikan tunai"));
            System.out.println("💸 " + accountHolderName + " menarik Rp" + amount);
        } else {
            System.out.println("❌ Saldo tidak mencukupi atau akun tidak aktif.");
        }
        return this;
    }

    // Transfer ke akun lain
    public void transfer(BankAccount target, double amount) {
        if (canWithdraw(amount) && isActive && target.isActive) {
            this.withdraw(amount);
            target.deposit(amount);
            history.add(new Transaction("TRANSFER_OUT", amount, "Transfer ke " + target.accountHolderName));
            target.history.add(new Transaction("TRANSFER_IN", amount, "Transfer dari " + this.accountHolderName));
            System.out.println("🔁 Transfer Rp" + amount + " dari " + this.accountHolderName + " ke " + target.accountHolderName);
        } else {
            System.out.println("❌ Transfer gagal!");
        }
    }

    // Hitung bunga tahunan
    public void calculateInterest(double rate) {
        if (!isActive) return;
        double interest = balance * (rate / 100);
        balance += interest;
        history.add(new Transaction("INTEREST", interest, "Bunga tahunan " + rate + "%"));
        System.out.println("💰 " + accountHolderName + " mendapat bunga Rp" + interest);
    }

    // Mengecek bisa withdraw atau tidak
    public boolean canWithdraw(double amount) {
        return amount > 0 && amount <= balance && isActive;
    }

    // Mengaktifkan akun
    public BankAccount activateAccount() {
        this.isActive = true;
        history.add(new Transaction("ACTIVATE", 0, "Akun diaktifkan kembali"));
        return this;
    }

    // Menonaktifkan akun
    public BankAccount deactivateAccount() {
        this.isActive = false;
        history.add(new Transaction("DEACTIVATE", 0, "Akun dinonaktifkan"));
        return this;
    }

    // Getter saldo
    public double getBalance() {
        return balance;
    }

    // Menampilkan saldo
    public void displayBalance() {
        System.out.println(accountHolderName + " (" + accountNumber + ") - Saldo: Rp" + balance);
    }

    // Menampilkan informasi akun
    public void getAccountInfo() {
        System.out.println("[" + accountNumber + "] " + accountHolderName + " | " + accountType +
                " | Saldo: Rp" + balance + " | Status: " + getAccountStatus());
    }

    // Status akun
    public String getAccountStatus() {
        return isActive ? "Aktif" : "Nonaktif";
    }

    // Cetak seluruh transaksi
    public void printStatement() {
        System.out.println("\n--- MUTASI REKENING: " + accountHolderName + " (" + accountNumber + ") ---");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}

// ===== CLASS TRANSACTION =====
class Transaction {
    private static int nextId = 1;
    private int transactionId;
    private String type;
    private double amount;
    private String timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = nextId++;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
    }

    public String toString() {
        return "#" + transactionId + " | " + type + " | Rp" + amount + " | " + timestamp + " | " + description;
    }
}

// ===== CLASS CUSTOMER =====
class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private List<BankAccount> accounts = new ArrayList<>();

    public Customer(String id, String name, String phone, String email) {
        this.customerId = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("📘 " + name + " menambahkan akun baru: " + account);
    }

    public void displayCustomerInfo() {
        System.out.println("ID: " + customerId);
        System.out.println("Nama: " + name);
        System.out.println("Telepon: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Jumlah Akun: " + accounts.size());
        System.out.println("--- Daftar Akun ---");
        for (BankAccount acc : accounts) {
            acc.getAccountInfo();
        }
    }
}
