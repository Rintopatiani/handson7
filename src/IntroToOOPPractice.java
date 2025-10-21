import java.util.*;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Tujuan:
         * - Memahami perbedaan antara pemrograman prosedural dan object-oriented.
         * - Menerapkan konsep class, object, method, dan constructor.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Data mahasiswa disimpan secara terpisah (tidak efisien)
        String namaMhs1 = "Rinto Pati Ani";
        String nimMhs1 = "2482011";
        String jurusanMhs1 = "Informatika";
        double ipkMhs1 = 3.75;

        String namaMhs2 = "Sarah Oktaviani";
        String nimMhs2 = "2482012";
        String jurusanMhs2 = "Sistem Informasi";
        double ipkMhs2 = 3.40;

        String namaMhs3 = "Daniel Manalu";
        String nimMhs3 = "2482013";
        String jurusanMhs3 = "Teknik Komputer";
        double ipkMhs3 = 3.10;

        // Print data mahasiswa (prosedural)
        System.out.println("Mahasiswa 1: " + namaMhs1 + " | " + nimMhs1 + " | " + jurusanMhs1 + " | IPK: " + ipkMhs1);
        System.out.println("Mahasiswa 2: " + namaMhs2 + " | " + nimMhs2 + " | " + jurusanMhs2 + " | IPK: " + ipkMhs2);
        System.out.println("Mahasiswa 3: " + namaMhs3 + " | " + nimMhs3 + " | " + jurusanMhs3 + " | IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        /*
         * 1. Duplikasi kode tinggi — setiap mahasiswa butuh banyak variabel.
         * 2. Sulit diubah dan dikembangkan — jika ada 100 mahasiswa, akan kacau.
         * 3. Tidak ada keterhubungan logika antar data (tidak terorganisir dengan baik).
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Membuat object mahasiswa menggunakan class Mahasiswa
        Mahasiswa m1 = new Mahasiswa("Rinto Pati Ani", "2482011", "Informatika", 3.75);
        Mahasiswa m2 = new Mahasiswa("Sarah Oktaviani", "2482012", "Sistem Informasi", 3.40);
        Mahasiswa m3 = new Mahasiswa("Daniel Manalu", "2482013", "Teknik Komputer", 3.10);

        // Menampilkan data menggunakan method class
        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA: PERPUSTAKAAN ===");

        Buku b1 = new Buku("Clean Code", "Robert C. Martin", "9780132350884", 2008);
        Buku b2 = new Buku("Thinking in Java", "Bruce Eckel", "9780131872486", 2006);
        Buku b3 = new Buku("Java: The Complete Reference", "Herbert Schildt", "9781260440232", 2019);

        Perpustakaan perpus = new Perpustakaan("Perpustakaan Universitas Advent Indonesia");
        perpus.tambahBuku(b1);
        perpus.tambahBuku(b2);
        perpus.tambahBuku(b3);

        // Simulasi peminjaman buku
        System.out.println("\nMahasiswa meminjam buku:");
        perpus.pinjamBuku(m1, b1);
        perpus.pinjamBuku(m2, b2);
        perpus.pinjamBuku(m1, b3); // pinjam lagi

        System.out.println("\nStatus buku setelah peminjaman:");
        perpus.tampilkanSemuaBuku();

        // Pengembalian buku
        System.out.println("\nPengembalian buku:");
        perpus.kembalikanBuku(m1, b1);
        perpus.kembalikanBuku(m2, b2);

        System.out.println("\nStatus buku setelah pengembalian:");
        perpus.tampilkanSemuaBuku();

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        /*
         * 1. Kode lebih terstruktur dan mudah dikelola.
         * 2. Reusable — class dapat digunakan kembali di proyek lain.
         * 3. Enkapsulasi melindungi data agar tidak sembarang diubah.
         * 4. Memudahkan pemeliharaan dan debugging.
         * 5. Representasi dunia nyata lebih alami dan mudah dipahami.
         */
    }
}

// ===== CLASS MAHASISWA =====
class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Method menampilkan informasi mahasiswa
    public void tampilkanInfo() {
        System.out.println(nama + " (" + nim + ") | " + jurusan + " | IPK: " + ipk +
                " | " + (isLulus() ? "LULUS" : "TIDAK LULUS") +
                " | Predikat: " + getPredikat());
    }

    // Cek kelulusan
    public boolean isLulus() {
        return ipk >= 2.75;
    }

    // Mengembalikan predikat berdasarkan IPK
    public String getPredikat() {
        if (ipk >= 3.75) return "Cumlaude";
        else if (ipk >= 3.5) return "Sangat Baik";
        else if (ipk >= 3.0) return "Baik";
        else if (ipk >= 2.75) return "Cukup";
        else return "Kurang";
    }

    // Getter
    public String getNama() {
        return nama;
    }
}

// ===== CLASS BUKU =====
class Buku {
    private String judul;
    private String penulis;
    private String isbn;
    private int tahunTerbit;
    private boolean tersedia = true;

    public Buku(String judul, String penulis, String isbn, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println(judul + " oleh " + penulis + " (" + tahunTerbit + ") | ISBN: " + isbn +
                " | " + (tersedia ? "Tersedia" : "Sedang Dipinjam"));
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void pinjam() {
        if (tersedia) {
            tersedia = false;
        } else {
            System.out.println("⚠ Buku \"" + judul + "\" sedang dipinjam!");
        }
    }

    public void kembalikan() {
        tersedia = true;
    }

    public String getJudul() {
        return judul;
    }
}

// ===== CLASS PERPUSTAKAAN =====
class Perpustakaan {
    private String namaPerpus;
    private List<Buku> daftarBuku = new ArrayList<>();

    public Perpustakaan(String namaPerpus) {
        this.namaPerpus = namaPerpus;
        System.out.println("Perpustakaan \"" + namaPerpus + "\" siap digunakan!");
    }

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tampilkanSemuaBuku() {
        for (Buku buku : daftarBuku) {
            buku.tampilkanInfo();
        }
    }

    public void pinjamBuku(Mahasiswa mahasiswa, Buku buku) {
        if (buku.isTersedia()) {
            buku.pinjam();
            System.out.println(mahasiswa.getNama() + " meminjam \"" + buku.getJudul() + "\"");
        } else {
            System.out.println("⚠ Buku \"" + buku.getJudul() + "\" tidak tersedia.");
        }
    }

    public void kembalikanBuku(Mahasiswa mahasiswa, Buku buku) {
        buku.kembalikan();
        System.out.println(mahasiswa.getNama() + " mengembalikan \"" + buku.getJudul() + "\"");
    }
}
