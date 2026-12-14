// INHERITANCE: DVD mewarisi ItemPerpustakaan
public class DVD extends ItemPerpustakaan {

    public DVD(String kode, String judul) {
        super(kode, judul); // memanggil constructor induk
    }

    @Override
    public String getJenis() {
        return "DVD";
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return hariTerlambat * 2000;
    }
}
