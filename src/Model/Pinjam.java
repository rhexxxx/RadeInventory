package Database;

public class Pinjam {
    private String idRental;
    private String idBarang;
    private int NIM;
    private int jumlah;
    private boolean status;

    public Pinjam(String idRental, String idBarang, int NIM, int jumlah, boolean status) {
        this.idRental = idRental;
        this.idBarang = idBarang; 
        this.NIM = NIM;
        this.jumlah = jumlah;
        this.status = status;
    }

    public void setIdBarang(String idBarang) {
        this.idBarang = idBarang;
    }

    public void setIdRental(String idRental) {
        this.idRental = idRental;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setNIM(int nIM) {
        NIM = nIM;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public String getIdRental() {
        return idRental;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getNIM() {
        return NIM;
    }

    public boolean getstatus(){
        return status;
    }
}
