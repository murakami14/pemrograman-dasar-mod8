public class Dosen extends Person {
    private String nidn;
    public Dosen() {
    }
    public Dosen(String set_nama, String set_alamat, String set_nidn) {
        super(set_nama, set_alamat);
        this.nidn = set_nidn;
    }
    public String getIdDosen() {
        return nidn;
    }
    public void setIdDosen(String set_nidn) {
        this.nidn = set_nidn;
    }
    public void infoDosen() {
        System.out.println("\nInfo Dosen");
        System.out.println("NIDN\t\t: " + getIdDosen());
        System.out.println("NAMA\t\t: " + getNama());
        System.out.println("ALAMAT\t\t: " + getAlamat());
    }
}