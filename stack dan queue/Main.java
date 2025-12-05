public class Main {                                  // Kelas utama, nama file: Main.java

    // ===================== STACK =====================
    static class IntStack {                           // Kelas untuk struktur data stack bertipe int
        private int[] data;                           // Array untuk menyimpan elemen stack
        private int top;                              // Menyimpan indeks elemen paling atas stack

        public IntStack(int capacity) {               // Konstruktor stack, menerima kapasitas maksimum
            data = new int[capacity];                 // Membuat array dengan ukuran sesuai kapasitas
            top = -1;                                 // Saat awal kosong, top = -1
        }

        public boolean isEmpty() {                    // Mengecek apakah stack kosong
            return top == -1;                         // Mengembalikan true jika top masih -1
        }

        public boolean isFull() {                     // Mengecek apakah stack penuh
            return top == data.length - 1;            // Mengembalikan true jika top di indeks terakhir
        }

        public void push(int value) {                 // Menambahkan satu elemen ke atas stack
            if (isFull()) {                           // Jika sudah penuh
                System.out.println("Stack penuh");    // Beri info ke pengguna
                return;                               // Keluar dari metode, tidak jadi menambah
            }
            top++;                                    // Geser top ke indeks berikutnya
            data[top] = value;                        // Simpan nilai baru di posisi top
        }

        public int pop() {                            // Mengambil elemen paling atas stack
            if (isEmpty()) {                          // Jika kosong
                System.out.println("Stack kosong");   // Beri info ke pengguna
                return -1;                            // Kembalikan -1 sebagai tanda gagal
            }
            int temp = data[top];                     // Ambil elemen di posisi top
            top--;                                    // Turunkan top karena elemen dihapus
            return temp;                              // Kembalikan nilai elemen yang di-pop
        }

        public void print() {                         // Menampilkan semua elemen stack
            System.out.print("Isi stack: ");          // Teks pembuka
            for (int i = top; i >= 0; i--) {          // Mulai dari atas sampai bawah
                System.out.print(data[i] + " ");      // Cetak elemen ke-i
            }
            System.out.println();                     // Pindah baris
        }
    }

    // ===================== QUEUE =====================
    static class IntQueue {                           // Kelas untuk struktur data queue bertipe int
        private int[] data;                           // Array untuk menyimpan elemen queue
        private int front;                            // Indeks elemen terdepan
        private int rear;                             // Indeks tempat menaruh elemen baru
        private int size;                             // Jumlah elemen yang sedang ada di queue

        public IntQueue(int capacity) {               // Konstruktor queue, menerima kapasitas
            data = new int[capacity];                 // Membuat array dengan ukuran kapasitas
            front = 0;                                // Awal: elemen depan di indeks 0
            rear = 0;                                 // Awal: elemen belakang juga di indeks 0
            size = 0;                                 // Awal: belum ada elemen
        }

        public boolean isEmpty() {                    // Mengecek apakah queue kosong
            return size == 0;                         // Kosong jika size = 0
        }

        public boolean isFull() {                     // Mengecek apakah queue penuh
            return size == data.length;               // Penuh jika size = panjang array
        }

        public void enqueue(int value) {              // Menambah elemen ke belakang queue
            if (isFull()) {                           // Jika sudah penuh
                System.out.println("Queue penuh");    // Beri info ke pengguna
                return;                               // Keluar, tidak jadi menambah
            }
            data[rear] = value;                       // Simpan nilai baru di indeks rear
            rear = (rear + 1) % data.length;          // Geser rear secara melingkar (circular)
            size++;                                   // Tambah jumlah elemen
        }

        public int dequeue() {                        // Mengambil elemen paling depan queue
            if (isEmpty()) {                          // Jika kosong
                System.out.println("Queue kosong");   // Beri info ke pengguna
                return -1;                            // Kembalikan -1 sebagai tanda gagal
            }
            int temp = data[front];                   // Ambil elemen di indeks front
            front = (front + 1) % data.length;        // Geser front secara melingkar
            size--;                                   // Kurangi jumlah elemen
            return temp;                              // Kembalikan nilai elemen yang di-dequeue
        }

        public void print() {                         // Menampilkan semua elemen queue
            System.out.print("Isi queue: ");          // Teks pembuka
            int index = front;                        // Mulai dari indeks front
            for (int i = 0; i < size; i++) {          // Ulangi sebanyak jumlah elemen
                System.out.print(data[index] + " ");  // Cetak elemen pada posisi index
                index = (index + 1) % data.length;    // Geser index secara melingkar
            }
            System.out.println();                     // Pindah baris
        }
    }

    public static void main(String[] args) {          // Titik awal eksekusi program
        IntStack stack = new IntStack(3);             // Membuat stack berkapasitas 3 elemen
        stack.push(10);                               // Masukkan 10 ke stack
        stack.push(20);                               // Masukkan 20 ke stack
        stack.push(30);                               // Masukkan 30 ke stack
        stack.print();                                // Tampilkan isi stack
        int x = stack.pop();                          // Ambil elemen paling atas
        System.out.println("Pop: " + x);              // Tampilkan nilai yang di-pop
        stack.print();                                // Tampilkan isi stack setelah pop

        IntQueue queue = new IntQueue(3);             // Membuat queue berkapasitas 3 elemen
        queue.enqueue(1);                             // Masukkan 1 ke queue
        queue.enqueue(2);                             // Masukkan 2 ke queue
        queue.enqueue(3);                             // Masukkan 3 ke queue
        queue.print();                                // Tampilkan isi queue
        int y = queue.dequeue();                      // Ambil elemen paling depan
        System.out.println("Dequeue: " + y);          // Tampilkan nilai yang di-dequeue
        queue.print();                                // Tampilkan isi queue setelah dequeue
    }                                                 // Akhir metode main
}                                                     // Akhir kelas Main
