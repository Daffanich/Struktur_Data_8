import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

class HashTable {
    private int size;
    private LinkedList<Integer>[] table;
    private int count;

    // SupressWarnings ditambahkan karena array of Generic types (LinkedList<Integer>[]) 
    // akan memicu unchecked type warning dari compiler Java saat array di-instansiasi.
    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        this.size = size;
        this.table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
        this.count = 0;
    }

    private int hashFunction(int key) {
        // Menggunakan Math.abs untuk mencegah error modulo jika angka negatif
        return Math.abs(key) % size;
    }

    public boolean insert(int key) {
        int index = hashFunction(key);
        if (!table[index].contains(key)) {
            table[index].add(key);
            count++;
            return true;
        }
        return false;
    }

    public boolean delete(int key) {
        int index = hashFunction(key);
        // Menggunakan Integer.valueOf(key) MENGHINDARI pemanggilan method remove(int index) 
        // melainkan memanggil remove(Object o) agar menghapus berdasarkan NILAI.
        if (table[index].remove(Integer.valueOf(key))) {
            count--;
            return true;
        }
        return false;
    }

    public boolean search(int key) {
        int index = hashFunction(key);
        return table[index].contains(key);
    }

    public void displayStats() {
        System.out.println("Total data saat ini: " + count);
    }
}

public class HashTableApp {
    public static void main(String[] args) {
        HashTable ht = new HashTable(150);

        // Membaca 100 data awal dari file data_100.txt
        try {
            File myObj = new File("data_100.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                if (!data.trim().isEmpty()) {
                    ht.insert(Integer.parseInt(data.trim()));
                }
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("ERROR KRITIKAL: File 'data_100.txt' tidak ditemukan!");
            System.out.println("Pastikan file tersebut berada di direktori yang sama dengan eksekusi program.");
            return; // Hentikan program
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Terdapat format angka yang tidak valid di dalam file.");
            return; // Hentikan program
        }

        System.out.println("======================================================");
        System.out.println("SISTEM HASH TABLE (JAVA - SEPARATE CHAINING)");
        System.out.println("100 Data acak unik dari file berhasil dimuat.");
        System.out.println("======================================================");

        Scanner input = new Scanner(System.in);
        while (true) {
            ht.displayStats();
            System.out.println("\nMenu Operasi:");
            System.out.println("1. INPUT DATA");
            System.out.println("2. HAPUS DATA");
            System.out.println("3. CARI DATA");
            System.out.println("4. KELUAR");
            System.out.print("Pilih menu (1/2/3/4): ");
            
            int pilihan;
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Kesalahan: Harap masukkan angka valid.\n");
                continue;
            }

            if (pilihan == 1) {
                System.out.print("Masukkan angka untuk diinput: ");
                try {
                    int angka = Integer.parseInt(input.nextLine());
                    if (ht.insert(angka)) {
                        System.out.println("Sukses: " + angka + " berhasil ditambahkan.");
                    } else {
                        System.out.println("Gagal: " + angka + " sudah ada (duplikat ditolak).");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Kesalahan: Input harus berupa angka.");
                }
            } else if (pilihan == 2) {
                System.out.print("Masukkan angka untuk dihapus: ");
                try {
                    int angka = Integer.parseInt(input.nextLine());
                    if (ht.delete(angka)) {
                        System.out.println("Sukses: " + angka + " berhasil dihapus.");
                    } else {
                        System.out.println("Gagal: " + angka + " tidak ditemukan.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Kesalahan: Input harus berupa angka.");
                }
            } else if (pilihan == 3) {
                System.out.print("Masukkan angka yang dicari: ");
                try {
                    int angka = Integer.parseInt(input.nextLine());
                    if (ht.search(angka)) {
                        System.out.println("Hasil: " + angka + " DITEMUKAN di dalam hash table.");
                    } else {
                        System.out.println("Hasil: " + angka + " TIDAK DITEMUKAN.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Kesalahan: Input harus berupa angka.");
                }
            } else if (pilihan == 4) {
                System.out.println("Keluar dari program. Terima kasih.");
                break;
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
            System.out.println("----------------------------------------");
        }
        input.close();
    }
}