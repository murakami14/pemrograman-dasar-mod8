package mod_8a;
public class Kakek {
    protected String nama_kakek;
    protected String pekerjaan_kakek;
    public Kakek() {
        System.out.println("CONTOH PROGRAM INHERITANCE/PEWARISAN");

        System.out.println("=====================================");
        System.out.println("Masukkan Construktor Kakek");
        System.out.println("- Dijalankan oleh class Bapak -");
        nama_kakek = "Monkey D. Garp";
        pekerjaan_kakek = "Wakil Laksamana Angkatan Laut";
    }
    public Kakek(String nm, String pk) {
        this.nama_kakek = nm;
        this.pekerjaan_kakek = pk;
    }
    public String getNama() {
        return nama_kakek;
    }
    public String getPekerjaan() {
        return pekerjaan_kakek;
    }
}