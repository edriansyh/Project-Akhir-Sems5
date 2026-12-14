// INHERITANCE: Majalah mewarisi ItemPerpustakaan
public class Majalah extends ItemPerpustakaan {

    public Majalah(String kode, String judul) {
        super(kode, judul); // memanggil constructor induk
    }

    @Override
    public String getJenis() {
        return "Majalah";
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return hariTerlambat * 500;
    }
}
