public class Main {                                      // Kelas utama, nama file: Main.java

    public static void main(String[] args) {             // Titik awal program dieksekusi
        int[] nilai = new int[5];                        // Deklarasi array int dengan kapasitas 5 elemen

        nilai[0] = 70;                                   // Mengisi elemen indeks 0 dengan nilai 70
        nilai[1] = 80;                                   // Mengisi elemen indeks 1 dengan nilai 80
        nilai[2] = 65;                                   // Mengisi elemen indeks 2 dengan nilai 65
        nilai[3] = 90;                                   // Mengisi elemen indeks 3 dengan nilai 90
        nilai[4] = 75;                                   // Mengisi elemen indeks 4 dengan nilai 75

        System.out.print("Isi array: ");                 // Menampilkan teks pembuka untuk isi array
        for (int i = 0; i < nilai.length; i++) {         // Perulangan dari indeks 0 sampai indeks terakhir
            System.out.print(nilai[i] + " ");            // Mencetak nilai pada indeks ke-i
        }
        System.out.println();                            // Pindah baris agar output rapi

        int jumlah = 0;                                  // Variabel untuk menyimpan total penjumlahan elemen
        for (int i = 0; i < nilai.length; i++) {         // Perulangan untuk mengakses setiap elemen array
            jumlah = jumlah + nilai[i];                  // Menambah elemen ke-i ke dalam variabel jumlah
        }

        double rataRata = (double) jumlah / nilai.length; // Menghitung rata-rata dengan membagi jumlah dengan banyak elemen
        System.out.println("Rata-rata: " + rataRata);    // Menampilkan nilai rata-rata ke layar

        int maksimum = nilai[0];                         // Menganggap elemen pertama sebagai nilai maksimum awal
        for (int i = 1; i < nilai.length; i++) {         // Perulangan dimulai dari indeks 1 sampai akhir
            if (nilai[i] > maksimum) {                   // Jika elemen ke-i lebih besar dari maksimum saat ini
                maksimum = nilai[i];                     // Perbarui nilai maksimum dengan elemen ke-i
            }
        }
        System.out.println("Nilai maksimum: " + maksimum); // Menampilkan nilai maksimum yang ditemukan

        int cari = 80;                                   // Nilai yang ingin dicari di dalam array
        int posisi = -1;                                 // Menyimpan indeks tempat nilai ditemukan, -1 artinya belum ditemukan
        for (int i = 0; i < nilai.length; i++) {         // Perulangan mengecek setiap elemen array
            if (nilai[i] == cari) {                      // Jika elemen ke-i sama dengan nilai yang dicari
                posisi = i;                              // Simpan indeks i ke variabel posisi
                break;                                   // Hentikan perulangan karena nilai sudah ditemukan
            }
        }

        if (posisi != -1) {                              // Jika posisi bukan -1 berarti nilai ditemukan
            System.out.println("Nilai " + cari +         // Tampilkan nilai yang dicari
                    " ditemukan pada indeks ke-" + posisi); // Sertakan informasi indeksnya
        } else {                                         // Jika posisi tetap -1
            System.out.println("Nilai " + cari +         // Tampilkan nilai yang dicari
                    " tidak ditemukan dalam array");     // Beri informasi bahwa nilai tidak ada di array
        }
    }                                                    // Akhir metode main
}                                                        // Akhir kelas Main
