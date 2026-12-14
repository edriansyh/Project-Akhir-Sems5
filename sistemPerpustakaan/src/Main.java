import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static Perpustakaan perpus = new Perpustakaan();

    public static void main(String[] args) {
        // Data awal
        perpus.tambahItem(new Buku("B01", "Belajar Java"));
        perpus.tambahItem(new Majalah("M01", "Majalah Teknologi"));
        perpus.tambahItem(new DVD("D01", "Tutorial OOP"));

        String pilih;
        do {
            System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
            System.out.println("1. Lihat koleksi");
            System.out.println("2. Tambah item");
            System.out.println("3. Pinjam item");
            System.out.println("4. Kembalikan item");
            System.out.println("0. Keluar");
            pilih = tanya("Pilih: ");
            System.out.println( " ");

            switch (pilih) {
                case "1": perpus.tampilkanSemua(); break;
                case "2": menuTambah(); break;
                case "3": menuPinjam(); break;
                case "4": menuKembali(); break;
                case "0": System.out.println("Terima kasih."); break;
                default: System.out.println("Pilihan tidak valid.");
            }
        } while (!pilih.equals("0"));
    }

    // Menampilkan pertanyaan lalu membaca jawaban
    private static String tanya(String pertanyaan) {
        System.out.print(pertanyaan);
        return input.nextLine().trim();
    }

    private static void menuTambah() {
        String jenis = tanya("Jenis (1=Buku, 2=Majalah, 3=DVD): ");
        String kode = tanya("Kode: ");
        String judul = tanya("Judul: ");
        if (kode.isEmpty() || judul.isEmpty()) {
            System.out.println("Kode dan judul wajib diisi.");
            return;
        }

        ItemPerpustakaan item;
        if (jenis.equals("1")) {
            item = new Buku(kode, judul);
        } else if (jenis.equals("2")) {
            item = new Majalah(kode, judul);
        } else if (jenis.equals("3")) {
            item = new DVD(kode, judul);
        } else {
            System.out.println("Jenis tidak valid.");
            return;
        }

        if (perpus.tambahItem(item)) {
            System.out.println("Item ditambahkan.");
        } else {
            System.out.println("Kode sudah dipakai.");
        }
    }

    private static void menuPinjam() {
        ItemPerpustakaan item = perpus.cariItem(tanya("Kode item: "));
        if (item == null) {
            System.out.println("Item tidak ditemukan.");
        } else {
            item.pinjam();
        }
    }

    private static void menuKembali() {
        ItemPerpustakaan item = perpus.cariItem(tanya("Kode item: "));
        if (item == null) {
            System.out.println("Item tidak ditemukan.");
            return;
        }
        if (!item.isDipinjam()) {
            System.out.println("Item ini tidak sedang dipinjam.");
            return;
        }

        int hari;
        try {
            hari = Integer.parseInt(tanya("Hari terlambat (0 jika tepat waktu): "));
        } catch (NumberFormatException e) {
            System.out.println("Harus berupa angka.");
            return;
        }
        if (hari < 0) {
            System.out.println("Hari tidak boleh negatif.");
            return;
        }

        item.kembalikan();
        System.out.println("Denda: Rp" + item.hitungDenda(hari)); // POLYMORPHISM
    }
}
