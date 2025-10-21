public class StaticVsInstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         *
         * Tujuan:
         * - Memahami perbedaan static dan instance.
         * - Mengetahui kapan menggunakan masing-masing.
         * - Melihat bagaimana data static dibagikan antar objek.
         * - Mengenal utility class dan static initialization.
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");

        Counter c1 = new Counter("Counter A");
        Counter c2 = new Counter("Counter B");
        Counter c3 = new Counter("Counter C");

        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();

        System.out.println("\nTotal global count (static): " + Counter.getGlobalCount());

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");

        double area = MathUtils.calculateCircleArea(7);
        System.out.println("Luas lingkaran (r=7): " + area);

        boolean isPrime = MathUtils.isPrime(17);
        System.out.println("Apakah 17 bilangan prima? " + isPrime);

        int factorial = MathUtils.factorial(5);
        System.out.println("Faktorial 5: " + factorial);

        double pow = MathUtils.power(2, 8);
        System.out.println("2 pangkat 8 = " + pow);

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");

        Counter a = new Counter("LocalCounter");
        a.incrementInstance();
        a.incrementInstance();
        System.out.println("Instance count (objek ini saja): " + a.getInstanceCount());
        System.out.println("Global count (semua objek): " + Counter.getGlobalCount());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");

        DatabaseConnection conn1 = DatabaseConnection.getConnection();
        conn1.connect();
        conn1.executeQuery("SELECT * FROM users");
        System.out.println("Active connections: " + DatabaseConnection.getActiveConnectionCount());

        DatabaseConnection conn2 = DatabaseConnection.getConnection();
        conn2.connect();
        conn2.executeQuery("UPDATE users SET name='Rinto'");
        System.out.println("Active connections: " + DatabaseConnection.getActiveConnectionCount());

        conn1.disconnect();
        conn2.disconnect();
        DatabaseConnection.closeAllConnections();

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");

        Student.setUniversityName("Universitas Advent Indonesia");
        Student s1 = new Student("2482011", "Rinto Pati Ani", "Informatika", 3.85);
        Student s2 = new Student("2482012", "Sarah Oktaviani", "Manajemen", 3.60);

        s1.displayStudentInfo();
        s2.displayStudentInfo();

        System.out.println("\nTotal mahasiswa: " + Student.getTotalStudents());
    }
}

// ===== CLASS COUNTER =====
class Counter {
    // Static variables (dibagikan ke semua objek)
    private static int globalCount = 0;
    public static final String APP_NAME;

    // Instance variables (unik per objek)
    private int instanceCount = 0;
    private String counterName;

    // Static initialization block
    static {
        APP_NAME = "Static Counter App";
        System.out.println("[Static Init] " + APP_NAME + " dimuat...");
    }

    // Constructor
    public Counter(String counterName) {
        this.counterName = counterName;
        globalCount++;
        instanceCount++;
    }

    // Static methods
    public static int getGlobalCount() {
        return globalCount;
    }

    public static void resetGlobalCount() {
        globalCount = 0;
    }

    public static void displayAppInfo() {
        System.out.println("Aplikasi: " + APP_NAME + " | Total Count: " + globalCount);
    }

    // Instance methods
    public int getInstanceCount() {
        return instanceCount;
    }

    public void incrementInstance() {
        instanceCount++;
        globalCount++;
    }

    public void displayCounterInfo() {
        System.out.println(counterName + " → Instance: " + instanceCount + ", Global: " + globalCount);
    }
}

// ===== CLASS MATHUTILS =====
class MathUtils {
    // Constants
    public static final double PI = 3.14159;
    public static final double E = 2.71828;

    // Private constructor (utility class)
    private MathUtils() {
        // Tidak boleh diinstansiasi
    }

    // Static utility methods
    public static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static double power(double base, int exponent) {
        double result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}

// ===== CLASS DATABASECONNECTION =====
class DatabaseConnection {
    // Static variables
    private static int maxConnections = 5;
    private static int activeConnections = 0;
    private static boolean isInitialized = false;

    // Instance variables
    private String connectionId;
    private boolean isConnected;
    private String database;

    // Static initialization
    static {
        System.out.println("[Static Init] Database system initialized...");
        isInitialized = true;
    }

    private DatabaseConnection(String connectionId) {
        this.connectionId = connectionId;
        this.database = "MainDB";
        this.isConnected = false;
    }

    // Static methods
    public static DatabaseConnection getConnection() {
        if (activeConnections < maxConnections) {
            activeConnections++;
            return new DatabaseConnection("CONN-" + activeConnections);
        } else {
            System.out.println("❌ Tidak bisa membuat koneksi baru. Pool penuh!");
            return null;
        }
    }

    public static void closeAllConnections() {
        activeConnections = 0;
        System.out.println("✅ Semua koneksi telah ditutup.");
    }

    public static int getActiveConnectionCount() {
        return activeConnections;
    }

    // Instance methods
    public void connect() {
        if (!isConnected) {
            isConnected = true;
            System.out.println("🔌 Koneksi " + connectionId + " tersambung ke " + database);
        }
    }

    public void disconnect() {
        if (isConnected) {
            isConnected = false;
            activeConnections--;
            System.out.println("❌ Koneksi " + connectionId + " diputus.");
        }
    }

    public void executeQuery(String query) {
        if (isConnected) {
            System.out.println("💾 [" + connectionId + "] Eksekusi query: " + query);
        } else {
            System.out.println("⚠️ Tidak bisa eksekusi query. Belum terhubung.");
        }
    }
}

// ===== CLASS STUDENT =====
class Student {
    // Static variables
    private static String universityName = "Unknown University";
    private static int totalStudents = 0;

    // Instance variables
    private String studentId;
    private String name;
    private String major;
    private double gpa;

    // Constructor
    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    // Static methods
    public static int getTotalStudents() {
        return totalStudents;
    }

    public static void setUniversityName(String name) {
        universityName = name;
    }

    public static String getUniversityName() {
        return universityName;
    }

    // Instance methods
    public void updateGPA(double newGPA) {
        this.gpa = newGPA;
    }

    public void displayStudentInfo() {
        System.out.println("[" + universityName + "] " + name + " (" + studentId + ") - " + major + ", GPA: " + gpa +
                (isHonorStudent() ? " 🎓 [Honors]" : ""));
    }

    public boolean isHonorStudent() {
        return gpa >= 3.75;
    }
}

