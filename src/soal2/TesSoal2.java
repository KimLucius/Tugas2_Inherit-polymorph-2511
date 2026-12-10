package soal2;

public class TesSoal2 {
    public static void main(String[] args) {
        System.out.println("=== Bagian A ===");
        Hewan h = new Kucing("Tom");
        h.makan();
        h.suara();

        Kucing k = (Kucing) h;
        k.panjat();

        Hewan h2 = new Hewan("Generik");
        if (h2 instanceof Kucing) {
            Kucing k2 = (Kucing) h2;
            k2.panjat();
        } else {
            System.out.println("h2 bukan instance dari Kucing, downcasting dibatalkan dengan aman.");
        }

        System.out.println("\n=== Bagian B ===");
        new B();

        System.out.println("\n=== Bagian C ===");
        Lingkaran l1 = new Lingkaran(5);
        Titik l2 = new Titik();
        Lingkaran l3 = new Titik();

        System.out.println(l1.luas());
        System.out.println(l2.luas());
        System.out.println(l3.luas());
    }
}
