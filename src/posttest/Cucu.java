package mod_8a;
public class Cucu extends Anak {
    protected String nama_anak = "Monkey D. Luffy";
    protected String pekerjaan_anak = "Raja Bajak Laut";

    public Cucu() {
        System.out.println("Nama Anak : " + nama_anak);
        System.out.println("Pekerjaan Anak : " + pekerjaan_anak);
    }

    public static void main(String args[]) {
        Cucu c = new Cucu();
        System.out.println("\nSaya adalah Cucu");
        System.out.println("Nama Saya : Monkey D. Cucu");
        System.out.println("Pekerjaan Saya : Calon Bajak Laut");
        System.out.println("");
    }
}