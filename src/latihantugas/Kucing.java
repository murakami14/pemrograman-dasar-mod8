package mod_8a;
public class Kucing extends Hewan {
    private String warnaBulu;

    public Kucing(String nama, String warnaBulu) {
        super(nama, "Mamalia");
        this.warnaBulu = warnaBulu;
    }

    public void mengeong() {
        System.out.println(nama + " berbunyi: Meong!");
    }

    public void infoKucing() {
        info();
        System.out.println("Bulu  : " + warnaBulu);
    }
}