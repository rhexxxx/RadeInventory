package Model;

public class Mahasiswa {
    private String NIM;
    private String nama;
    private String noTelp;

    public Mahasiswa(String NIM, String nama, String noTelp){
        this.NIM = NIM;
        this.nama = nama;
        this.noTelp = noTelp;
    }

    public String getNIM() {
        return NIM;
    }

    public String getNama() {
        return nama;
    }

    public String getNoTelp() {
        return noTelp;
    }

    public void setNIM(String nIM) {
        NIM = nIM;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }
}
