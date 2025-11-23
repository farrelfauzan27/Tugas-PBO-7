class TeksSumpahPemuda {
    String kalimat;

    TeksSumpahPemuda() {
        kalimat = "Kami putra dan putri Indonesia";
    }

    void tampilLanjutan() {
        System.out.println(kalimat + ", berbangsa satu, bangsa Indonesia.");
    }
}

public class SumpahPemuda {
    public static void main(String[] args) {
        TeksSumpahPemuda sp = new TeksSumpahPemuda();
        sp.tampilLanjutan();
    }
}