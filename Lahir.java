class TebakLahir {
    int hitung(int bulan, int tanggal) {
        return (bulan * 100) + tanggal;
    }
}

public class Lahir {
    public static void main(String[] args) {
        TebakLahir tl = new TebakLahir();
        int kode = tl.hitung(1, 14);
        System.out.println("Kode lahir: " + kode);
    }
}