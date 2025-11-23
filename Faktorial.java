class Hitung {
    int faktorial(int n) {
        if (n == 1) return 1;
        return n * faktorial(n - 1);
    }
}

public class Faktorial {
    public static void main(String[] args) {
        Hitung h = new Hitung();
        System.out.println("Faktorial 5 = " + h.faktorial(5));
    }
}