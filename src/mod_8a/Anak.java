package mod_8a;
public class Anak extends Ayah {
    public Anak() {
        System.out.println("Nama Ayah : " + nama_ayah);
        System.out.println("Pekerjaan Ayah : " + pekerjaan_ayah);
    }
    public static void main(String args[]) {
        Anak a = new Anak();
        System.out.println("\nSaya adalah Anak");
        System.out.println("Nama Saya : Monkey D. Luffy");
        System.out.println("Pekerjaan Saya : Raja Bajak Laut");
        System.out.println("");
    }
}