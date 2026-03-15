/*
Kelompok:
1. Asma' Ghaitsani Fuaizah - 2902737703
2. Dendy Ramdhan Fauzy - 2902724966
3. Dwilala Asyirotul Aminiyah - 2902692762
4. Jason  Christofer Handika - 2902689566
*/

// Class Lagu
class Lagu {

    // Enkapsulasi: atribut dibuat private
    private String judul;
    private String artis;
    private double durasi;

    // Constructor
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public double getDurasi() {
        return durasi;
    }

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Method menampilkan informasi lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + durasi + " menit");
    }
}

// Parent Class
class User {

    protected String nama;

    public User(String nama) {
        this.nama = nama;
    }

    // Method yang akan dioverride
    public void tampilkanAkses() {
        System.out.println("Akses pengguna umum.");
    }
}

// Child Class Admin
class Admin extends User {

    public Admin(String nama) {
        super(nama);
    }

    // Method untuk menambahkan lagu
    public void tambahLagu(Lagu[] playlist, Lagu lagu, int index) {

        if (index < playlist.length) {
            playlist[index] = lagu;
            System.out.println("Admin menambahkan lagu: " + lagu.getJudul());
        } else {
            System.out.println("Playlist penuh.");
        }

    }

    // Polymorphism
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin dapat menambahkan lagu dan melihat playlist.");
    }
}

// Child Class Member
class Member extends User {

    public Member(String nama) {
        super(nama);
    }

    // Melihat playlist
    public void lihatPlaylist(Lagu[] playlist) {

        System.out.println("\nDaftar Lagu:");

        for (int i = 0; i < playlist.length; i++) {

            if (playlist[i] != null) {

                playlist[i].tampilkanInfo();
                System.out.println("----------------");

            }

        }

    }

    // Mencari lagu berdasarkan judul
    public void cariLagu(Lagu[] playlist, String judulCari) {

        boolean ditemukan = false;

        for (int i = 0; i < playlist.length; i++) {

            if (playlist[i] != null &&
                playlist[i].getJudul().equalsIgnoreCase(judulCari)) {

                System.out.println("\nLagu ditemukan:");
                playlist[i].tampilkanInfo();
                ditemukan = true;

            }

        }

        if (!ditemukan) {
            System.out.println("Lagu tidak ditemukan.");
        }

    }

    // Menghitung rata-rata durasi
    public void rataRataDurasi(Lagu[] playlist) {

        double total = 0;
        int jumlah = 0;

        for (int i = 0; i < playlist.length; i++) {

            if (playlist[i] != null) {
                total += playlist[i].getDurasi();
                jumlah++;
            }

        }

        if (jumlah > 0) {

            double rata = total / jumlah;
            System.out.println("\nRata-rata durasi lagu: " + rata + " menit");

        }

    }

    // Polymorphism
    @Override
    public void tampilkanAkses() {
        System.out.println("Member dapat melihat playlist, mencari lagu, dan menghitung rata-rata durasi.");
    }
}

// Class utama
public class Main {

    public static void main(String[] args) {

        // Membuat array playlist
        Lagu[] playlist = new Lagu[5];

        // Membuat objek admin
        Admin admin = new Admin("Admin Playlist");

        // Admin menambahkan lagu
        admin.tambahLagu(playlist, new Lagu("XXL", "Lany", 3.3), 0);
        admin.tambahLagu(playlist, new Lagu("Yellow", "Coldplay", 4.2), 1);
        admin.tambahLagu(playlist, new Lagu("Out Of My League", "Lany", 3.2), 2);

        // Menampilkan akses admin
        admin.tampilkanAkses();

        // Membuat objek member
        Member member = new Member("User Playlist");

        // Member melihat playlist
        member.lihatPlaylist(playlist);

        // Member mencari lagu
        member.cariLagu(playlist, "XXL");

        // Member menghitung rata-rata durasi
        member.rataRataDurasi(playlist);

        // Menampilkan akses member
        member.tampilkanAkses();

    }
}