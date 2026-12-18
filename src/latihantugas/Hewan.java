package mod_8a;
public class Hewan {
    protected String nama;
    protected String jenis;

    public Hewan(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void info() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}