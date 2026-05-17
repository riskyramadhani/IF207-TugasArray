import java.util.Scanner;

public class tugaspendakiansemeru {

    public static void main(String[] args) {
        // Peta (6 Baris x 12 Kolom)
        String[][] peta = {
            {"P",   "X",  "X",  "X", "X", "X",  "X",    "X",    "X", "H", "H", "H"},
            {"H",   "X",  "H",  "H", "H", "X",  "X",    "P3",   "X", "H", "X", "H"},
            {"H",   "X",  "X",  "X", "H", "P4", "H",    "H",    "H", "H", "X", "H"},
            {"H",   "TC", "H",  "H", "H", "X",  "H",    "H",    "X", "X", "X", "H"},
            {"H",   "H",  "X",  "H", "H", "X",  "P2",   "X",    "X", "X", "X", "H"},
            {"P5",  "H",  "X",  "RK", "H", "X",  "H",    "H",    "H", "H", "H", "P1"},
}; 
// STANDARD INPUT
Scanner input = new Scanner(System.in);

// Input Posisi Awal Start
System.out.print("Masukkan Posisi Awal (P1/P2/P3/P4/P5/RK/TC) : ");
String posAwal = input.next().toUpperCase();

// Variables untuk koordinat start
int baris = 5;
int kolom = 11;

// Penentuan koordinat berdasarkan nama Pos
switch (posAwal) {
    case "P1" : baris = 5; kolom = 11; break;
    case "P2" : baris = 4; kolom = 6; break;
    case "P3" : baris = 2; kolom = 7; break;
    case "P4" : baris = 3; kolom = 5; break;
    case "P5" : baris = 5; kolom = 0; break;
    case "RK" : baris = 5; kolom = 3; break;
    case "TC" : baris = 4; kolom = 1; break;
    default:
        System.out.println("Pos tidak valid! Otomatis mulai dari P1.");
        posAwal = "P1";
        baris = 5; kolom = 11;
        break;
}

// Input Tenaga dan Jalur
System.out.print("Masukkan Jumlah Tenaga : ");
int tenaga = input.nextInt();

System.out.print("Masukkan Jalur Pendakian : ");
String jalur = input.next();

input.close();

// Proses Pergerakan Jalur
boolean sukses = false;
// System.out.println("\n-- PROSES PENGECEKAN PROGRESS ---");
System.out.println("Mulai mendaki dari: " + posAwal + " [" + baris + "][" + kolom + "]");

for (int i = 0; i < jalur.length(); i++) {
    char perintah = jalur.charAt(i);

    switch (perintah) {
        case 'L': kolom--; break;
        case 'R': kolom++; break;
        case 'U': baris--; break;
        case 'D': baris++; break;
    }
    tenaga--;

    // Fitur Istirahat
    if (perintah == 'r') {
        String lokasiSekarang = peta[baris][kolom];
        if (lokasiSekarang.equals("H")||lokasiSekarang.equals("P")) {
            System.out.println("Mohon maaf, istirahat hanya diperbolehkan pada area pos yang tersedia");
            return;
        } else {
            tenaga += 10;
            continue;
        }
    }

    // Validasi posisi baris kolom "RK"
    if (peta[baris][kolom].equals("RK")) {
        System.out.println("Anda berada di Pos Ranu Kumbolo");
        return;
    } 

    // Validasi batas peta
    if(baris < 0 || baris >= 6 || kolom < 0 || kolom >= 11) {
        System.out.println("Jalur anda salah, anda keluar dari jalur peta pendakian tenaga ada sisa " + tenaga);
        return;
    }
    // Validasi Jurang 'X'
    if(peta[baris][kolom].equals("X")) {
        System.out.println("Jalur anda salah, anda masuk ke jalur yang dilarang 'X' ");
        return;
    }
    // Validasi Sampai Puncak
    if (peta[baris][kolom].equals("P")){
        sukses = true;
        break;
    }
    
    // Validasi Habis Tenaga
    if (tenaga <= 0 && i < jalur.length() - 1) {
        System.out.println("Jalur anda benar, tapi tenaga anda tidak kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
        return;
    }
}
 // Standard Output Hasil AKHIR
 if (sukses) {
    System.out.println("Selamat pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga);
 } else {
    System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
 }  
    }

}