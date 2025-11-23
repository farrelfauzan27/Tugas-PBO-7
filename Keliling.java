class PersegiPanjang {
    int keliling(int p, int l) {
        return 2 * (p + l);
    }
}

public class Keliling {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang();
        int hasil = pp.keliling(10, 5);
        System.out.println("Keliling: " + hasil);
    }
}