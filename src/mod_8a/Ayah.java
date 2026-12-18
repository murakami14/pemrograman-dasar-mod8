package mod_8a;
public class Ayah extends Kakek {
    protected String nama_ayah;
    protected String pekerjaan_ayah;
    public Ayah() {

        System.out.println("Nama Kakek : " + nama_kakek);
        System.out.println("Pekerjaan Kakek : " + pekerjaan_kakek);
        System.out.println("\n");
        System.out.println("Masukkan Construktor Ayah");
        System.out.println("- Dijalankan oleh class Anak-");
        nama_ayah = "Monkey D. Dragon";
        pekerjaan_ayah = "Kapten Pejuang Kemerdekaan";
    }
    public Ayah(String nm, String pk) {
        this.nama_ayah = nm;
        this.pekerjaan_ayah = pk;
    }
    public String getNama() {
        return nama_ayah;
    }
    public String getPekerjaan() {
        return pekerjaan_ayah;
    }
    public static void main(String args[]) {
        Ayah a = new Ayah();
    }
}