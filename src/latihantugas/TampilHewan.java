package mod_8a;
public class TampilHewan {
    public static void main(String[] args) {
        Kucing k = new Kucing("Mimi", "Oranye");
        System.out.println("=== Info Kucing ===");
        k.infoKucing();
        k.makan();
        k.mengeong();

        System.out.println("\n=== Info Burung ===");
        Burung b = new Burung("Kenari", 150);
        b.infoBurung();
        b.makan();
        b.terbang();
    }
}