package Model;

public class Barang {
    private String kode;
    private String nama;
    private int stok;
    private String gambar;
    
    public Barang(String kode, String nama, int stok, String gambar){
        this.kode = kode;
        this.nama = nama;
        this.stok = stok;
        this.gambar = gambar;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getGambar() {
        return gambar;
    }

    public int getStok() {
        return stok;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return kode + " - " + nama + " (Stok: " + stok + ")";
    }
}
