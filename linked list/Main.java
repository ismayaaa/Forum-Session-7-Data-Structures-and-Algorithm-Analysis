public class Main {                                      // Kelas utama, nama file: Main.java

    // ===================== NODE =====================
    static class Node {                                  // Kelas Node untuk menyimpan satu elemen linked list
        int data;                                        // Menyimpan nilai (data) yang akan disimpan di list
        Node next;                                       // Menyimpan referensi ke node berikutnya

        Node(int data) {                                 // Konstruktor Node, menerima sebuah nilai
            this.data = data;                            // Mengisi field data dengan nilai dari parameter
            this.next = null;                            // Awalnya belum terhubung ke node lain (next = null)
        }
    }

    // ===================== LINKED LIST =====================
    static class IntLinkedList {                         // Kelas untuk linked list berisi bilangan bulat
        private Node head;                               // Menunjuk ke node pertama dalam list
        private Node tail;                               // Menunjuk ke node terakhir dalam list
        private int size;                                // Menyimpan jumlah elemen dalam list

        public IntLinkedList() {                         // Konstruktor linked list tanpa parameter
            head = null;                                 // Awalnya list kosong, head = null
            tail = null;                                 // Karena kosong, tail juga null
            size = 0;                                    // Jumlah elemen awal adalah 0
        }

        public boolean isEmpty() {                       // Mengecek apakah list kosong
            return size == 0;                            // List kosong jika size sama dengan 0
        }

        public void addFirst(int value) {                // Menambah elemen di depan (awal) list
            Node baru = new Node(value);                 // Membuat node baru berisi value
            if (isEmpty()) {                             // Jika list masih kosong
                head = baru;                             // Head menunjuk ke node baru
                tail = baru;                             // Tail juga menunjuk ke node baru (hanya satu elemen)
            } else {                                     // Jika list sudah berisi elemen
                baru.next = head;                        // Node baru menunjuk ke node yang sebelumnya jadi head
                head = baru;                             // Head dipindahkan ke node baru
            }
            size++;                                      // Menambah pencatatan jumlah elemen
        }

        public void addLast(int value) {                 // Menambah elemen di belakang (akhir) list
            Node baru = new Node(value);                 // Membuat node baru berisi value
            if (isEmpty()) {                             // Jika list kosong
                head = baru;                             // Head langsung menunjuk node baru
                tail = baru;                             // Tail juga menunjuk node baru
            } else {                                     // Jika list tidak kosong
                tail.next = baru;                        // Node terakhir saat ini menunjuk ke node baru
                tail = baru;                             // Tail dipindah ke node baru sebagai elemen terakhir
            }
            size++;                                      // Menambah jumlah elemen
        }

        public int removeFirst() {                       // Menghapus elemen pertama dan mengembalikan nilainya
            if (isEmpty()) {                             // Jika list kosong
                System.out.println("List kosong");       // Tampilkan pesan ke pengguna
                return -1;                               // Kembalikan -1 sebagai tanda gagal
            }
            int nilai = head.data;                       // Simpan nilai dari node pertama
            head = head.next;                            // Geser head ke node berikutnya
            if (head == null) {                          // Jika setelah digeser tidak ada node lagi
                tail = null;                             // Tail juga harus menjadi null (list kembali kosong)
            }
            size--;                                      // Kurangi jumlah elemen
            return nilai;                                // Kembalikan nilai yang dihapus
        }

        public boolean removeValue(int value) {          // Menghapus node pertama yang nilainya sama dengan value
            if (isEmpty()) {                             // Jika list kosong
                System.out.println("List kosong");       // Beri pesan ke pengguna
                return false;                            // Tidak ada yang dihapus
            }
            if (head.data == value) {                    // Jika nilai yang dicari ada di node pertama
                removeFirst();                           // Gunakan metode removeFirst untuk menghapusnya
                return true;                             // Berhasil menghapus
            }
            Node prev = head;                            // Node sebelumnya, mulai dari head
            Node curr = head.next;                       // Node yang sedang dicek, mulai dari elemen kedua
            while (curr != null && curr.data != value) { // Loop selama belum ketemu dan belum mencapai akhir
                prev = curr;                             // Geser prev ke node saat ini
                curr = curr.next;                        // Geser curr ke node berikutnya
            }
            if (curr == null) {                          // Jika curr null artinya nilai tidak ditemukan
                return false;                            // Mengembalikan false, tidak ada penghapusan
            }
            prev.next = curr.next;                       // Lewati node curr sehingga terhapus dari rantai
            if (curr == tail) {                          // Jika node yang dihapus adalah tail
                tail = prev;                             // Tail dipindah ke node sebelumnya
            }
            size--;                                      // Kurangi jumlah elemen
            return true;                                 // Berhasil menghapus
        }

        public void printList() {                        // Menampilkan seluruh isi linked list
            System.out.print("Isi list: ");              // Teks pembuka
            Node bantu = head;                           // Mulai dari node pertama
            while (bantu != null) {                      // Ulangi selama belum sampai akhir list
                System.out.print(bantu.data + " ");      // Cetak data di node saat ini
                bantu = bantu.next;                      // Pindah ke node berikutnya
            }
            System.out.println();                        // Pindah baris setelah selesai mencetak
        }

        public int getSize() {                           // Mengembalikan jumlah elemen di list
            return size;                                 // Mengembalikan nilai size
        }
    }

    public static void main(String[] args) {             // Titik mulai eksekusi program
        IntLinkedList list = new IntLinkedList();        // Membuat objek linked list kosong

        list.addFirst(20);                               // Menambah 20 di depan, list: 20
        list.addFirst(10);                               // Menambah 10 di depan, list: 10 -> 20
        list.addLast(30);                                // Menambah 30 di belakang, list: 10 -> 20 -> 30
        list.addLast(40);                                // Menambah 40 di belakang, list: 10 -> 20 -> 30 -> 40
        list.printList();                                // Menampilkan isi list saat ini

        int hapusAwal = list.removeFirst();              // Menghapus elemen pertama (10)
        System.out.println("Hapus pertama: " + hapusAwal); // Menampilkan nilai yang dihapus
        list.printList();                                // Menampilkan list setelah penghapusan awal

        boolean hapus30 = list.removeValue(30);          // Menghapus node dengan nilai 30
        System.out.println("Hapus 30 berhasil? " + hapus30); // Menampilkan apakah penghapusan berhasil
        list.printList();                                // Menampilkan list setelah menghapus 30

        System.out.println("Jumlah elemen: " +           // Menampilkan jumlah elemen yang tersisa
                list.getSize());                         // Memanggil getSize untuk mendapatkan size
    }                                                    // Akhir metode main
}                                                        // Akhir kelas Main
