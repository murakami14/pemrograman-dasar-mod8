public class Tampil {
    public static void main(String args[]) {
        Person a = new Person("AQSA", "CIJOHO");
        a.infoPerson();
        Dosen b = new Dosen("ARSAKHA", "PASAPEN", "21001");
        b.infoDosen();
        Mahasiswa c = new Mahasiswa("AWIRARANGAN", "KUNINGAN",
                "22001");
        c.infoMahasiswa();
    }
}