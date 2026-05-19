class HashTable:
    def __init__(self, size=150):
        self.size = size
        self.table = [[] for _ in range(self.size)]
        self.count = 0

    def _hash_function(self, key):
        return key % self.size

    def insert(self, key):
        index = self._hash_function(key)
        if key not in self.table[index]:
            self.table[index].append(key)
            self.count += 1
            return True
        return False

    def delete(self, key):
        index = self._hash_function(key)
        if key in self.table[index]:
            self.table[index].remove(key)
            self.count -= 1
            return True
        return False

    def search(self, key):
        index = self._hash_function(key)
        return key in self.table[index]

    def display_stats(self):
        print(f"Total data saat ini: {self.count}")

def main():
    ht = HashTable()

    # Membaca 100 data awal dari file data_100.txt
    try:
        with open('data_100.txt', 'r') as file:
            for line in file:
                # Mengubah teks menjadi integer lalu di-insert
                ht.insert(int(line.strip()))
    except FileNotFoundError:
        print("ERROR KRITIKAL: File 'data_100.txt' tidak ditemukan!")
        print("Pastikan file tersebut berada di satu folder yang sama dengan skrip ini.")
        return # Hentikan program jika data inti tidak ada
    except ValueError:
        print("ERROR: Terdapat baris kosong atau data yang bukan angka di dalam file.")
        return

    print("======================================================")
    print("SISTEM HASH TABLE (PYTHON - SEPARATE CHAINING)")
    print("100 Data acak unik dari file berhasil dimuat.")
    print("======================================================")

    while True:
        ht.display_stats()
        print("\nMenu Operasi:")
        print("1. INPUT DATA")
        print("2. HAPUS DATA")
        print("3. CARI DATA")
        print("4. KELUAR")
        
        try:
            pilihan = int(input("Pilih menu (1/2/3/4): "))
        except ValueError:
            print("Kesalahan: Harap masukkan angka valid.\n")
            continue

        if pilihan == 1:
            try:
                angka = int(input("Masukkan angka untuk diinput: "))
                if ht.insert(angka):
                    print(f"Sukses: {angka} berhasil ditambahkan.")
                else:
                    print(f"Gagal: {angka} sudah ada di dalam himpunan (duplikat ditolak).")
            except ValueError:
                print("Kesalahan: Input harus berupa angka.")

        elif pilihan == 2:
            try:
                angka = int(input("Masukkan angka untuk dihapus: "))
                if ht.delete(angka):
                    print(f"Sukses: {angka} berhasil dihapus dari sistem.")
                else:
                    print(f"Gagal: {angka} tidak ditemukan.")
            except ValueError:
                print("Kesalahan: Input harus berupa angka.")

        elif pilihan == 3:
            try:
                angka = int(input("Masukkan angka yang dicari: "))
                if ht.search(angka):
                    print(f"Hasil: {angka} DITEMUKAN di dalam hash table.")
                else:
                    print(f"Hasil: {angka} TIDAK DITEMUKAN.")
            except ValueError:
                print("Kesalahan: Input harus berupa angka.")

        elif pilihan == 4:
            print("Keluar dari program. Terima kasih.")
            break
        else:
            print("Pilihan tidak valid. Silakan coba lagi.")
        
        print("-" * 40)

if __name__ == "__main__":
    main()