public class Person {
    private String nama;
    private String alamat;
    public Person() {
    }
    public Person(String set_nama, String set_alamat) {
        this.nama = set_nama;
        this.alamat = set_alamat;
    }

    public String getNama() {
        return nama;
    }
    public String getAlamat() {
        return alamat;
    }

    public void setNama(String set_nama) {
        this.nama = set_nama;
    }
    public void setAlamat(String set_alamat) {
        this.alamat = set_alamat;
    }

    public void infoPerson() {
        System.out.println("\nInfo Person");
        System.out.println("Nama\t\t: " + getNama());
        System.out.println("Alamat\t\t: " + getAlamat());
    }
}