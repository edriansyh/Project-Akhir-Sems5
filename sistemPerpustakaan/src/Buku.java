// INHERITANCE: Buku mewarisi ItemPerpustakaan
public class Buku extends ItemPerpustakaan {

    public Buku(String kode, String judul) {
        super(kode, judul); // memanggil constructor induk
    }

    @Override
    public String getJenis() {
        return "Buku";
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return hariTerlambat * 1000;
    }
}
