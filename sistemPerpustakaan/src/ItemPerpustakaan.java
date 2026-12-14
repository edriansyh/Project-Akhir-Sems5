// ABSTRACT CLASS: induk semua item, tidak bisa dibuat object-nya langsung
public abstract class ItemPerpustakaan implements BisaDipinjam {
    // ENCAPSULATION: atribut private, diakses lewat method
    private String kode;
    private String judul;
    private boolean dipinjam;

    // CONSTRUCTOR
    public ItemPerpustakaan(String kode, String judul) {
        this.kode = kode;
        this.judul = judul;
        this.dipinjam = false;
    }

    // GETTER
    public String getKode() { return kode; }
    public String getJudul() { return judul; }
    public boolean isDipinjam() { return dipinjam; }

    // SETTER
    public void setJudul(String judul) { this.judul = judul; }

    @Override
    public void pinjam() {
        if (dipinjam) {
            System.out.println("Item sedang dipinjam.");
        } else {
            dipinjam = true;
            System.out.println("Berhasil dipinjam.");
        }
    }

    @Override
    public void kembalikan() {
        if (!dipinjam) {
            System.out.println("Item ini tidak sedang dipinjam.");
        } else {
            dipinjam = false;
            System.out.println("Berhasil dikembalikan.");
        }
    }

    // ABSTRACT METHOD: isinya ditentukan oleh subclass
    public abstract String getJenis();
    public abstract int hitungDenda(int hariTerlambat);

    public void tampilkanInfo() {
        System.out.println(kode + " | " + getJenis() + " | " + judul
                + " | " + (dipinjam ? "Dipinjam" : "Tersedia"));
    }
}

