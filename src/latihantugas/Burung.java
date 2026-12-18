package mod_8a;
public class Burung extends Hewan {
    private double jarakTerbang;

    public Burung(String nama, double jarakTerbang) {
        super(nama, "Aves");
        this.jarakTerbang = jarakTerbang;
    }

    public void terbang() {
        System.out.println(nama + " terbang sejauh " + jarakTerbang + " meter");
    }

    public void infoBurung() {
        info();
        System.out.println("Jarak terbang : " + jarakTerbang + " m");
    }
}