import java.util.ArrayList;

// Class pengelola koleksi
public class Perpustakaan {
    // ARRAYLIST bertipe induk, jadi bisa menampung Buku, Majalah, dan DVD
    private ArrayList<ItemPerpustakaan> koleksi = new ArrayList<>();

    // Menambah item, ditolak jika kode sudah dipakai
    public boolean tambahItem(ItemPerpustakaan item) {
        if (cariItem(item.getKode()) != null) {
            return false;
        }
        koleksi.add(item);
        return true;
    }

    // Mencari item berdasarkan kode, null jika tidak ada
    public ItemPerpustakaan cariItem(String kode) {
        for (ItemPerpustakaan item : koleksi) {
            if (item.getKode().equalsIgnoreCase(kode)) {
                return item;
            }
        }
        return null;
    }

    public void tampilkanSemua() {
        if (koleksi.isEmpty()) {
            System.out.println("Koleksi masih kosong.");
            return;
        }
        for (ItemPerpustakaan item : koleksi) {
            item.tampilkanInfo(); // hasil getJenis() mengikuti jenis object asli
        }
    }
}
