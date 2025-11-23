class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    DataMahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampil() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class InputNama {
    public static void main(String[] args) {
        DataMahasiswa m = new DataMahasiswa("Farrel", "076", "IF-C 24");
        m.tampil();
    }
}