public class Mahasiswa extends Person {
    private String nim;
    public Mahasiswa() {
    }
    public Mahasiswa(String set_nama, String set_alamat, String set_nim) {
        super(set_nama, set_alamat);
        this.nim = set_nim;
    }
    public String getNim() {
        return nim;
    }
    public void setNim(String set_nim) {
        this.nim = set_nim;
    }
    public void infoMahasiswa() {
        System.out.println("\nInfo Mahasiswa");
        System.out.println("\nNIM\t\t: " + getNim());
        System.out.println("NAMA\t\t: " + getNama());
        System.out.println("ALAMAT\t\t: " + getAlamat());
    }
}