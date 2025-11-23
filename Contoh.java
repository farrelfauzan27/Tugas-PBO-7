//-kelas adalah blueprint
//objek adalah hasil nyata dari kelas tersebut
//proses: buat class berisi atribut dan method
//gunakan keyword new untuk membuat objek
//objek akan punya salinan atribut dan method milik class
//contoh program:

class NamaMahasiswa {
    String nama;
    String npm;

    void tampil() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM : " + npm);
    }
}

public class Contoh {
    public static void main(String[] args) {
        NamaMahasiswa mhs = new NamaMahasiswa();
        mhs.nama = "Farrel";
        mhs.npm = "076";
        mhs.tampil();
    }
}
