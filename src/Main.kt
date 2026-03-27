fun main() {
    println("=== 1. Fungsi Tanpa Parameter ===")
    tampilkanPesanSelamatDatang()

    println("\n=== 2. Fungsi dengan Parameter Wajib ===")
    val panjang = 10
    val lebar = 5
    val luas = hitungLuasPersegi(panjang, lebar)
    println("Luas persegi dengan panjang $panjang dan lebar $lebar adalah: $luas")

    println("\n=== 3. Fungsi dengan Parameter Default ===")
    // a. Memanggil dengan semua parameter disediakan (mengabaikan nilai default)
    tampilkanProfil("Andi", 25, "Bandung")

    // b. Memanggil hanya dengan parameter wajib (menggunakan nilai default untuk umur dan kota)
    tampilkanProfil("Budi")

    // c. Memanggil dengan parameter wajib dan salah satu parameter opsional menggunakan 'Named Argument'
    tampilkanProfil("Siti", kota = "Surabaya")
}

// ---------------------------------------------------------
// DEKLARASI FUNGSI
// ---------------------------------------------------------

// 1. Fungsi tanpa parameter
// Fungsi ini tidak menerima input apa pun saat dipanggil.
fun tampilkanPesanSelamatDatang() {
    println("Halo! Selamat datang di Aplikasi Belajar Kotlin.")
}

// 2. Fungsi dengan parameter wajib
// Fungsi ini mengharuskan kita memasukkan nilai 'panjang' dan 'lebar' saat dipanggil.
// ": Int" di akhir menandakan fungsi ini mengembalikan nilai berupa angka bulat (Integer).
fun hitungLuasPersegi(panjang: Int, lebar: Int): Int {
    return panjang * lebar
}

// 3. Fungsi dengan parameter default
// Parameter 'nama' adalah wajib.
// Parameter 'umur' memiliki nilai default 18.
// Parameter 'kota' memiliki nilai default "Jakarta".
fun tampilkanProfil(nama: String, umur: Int = 18, kota: String = "Jakarta") {
    println("- Profil Pengguna -> Nama: $nama, Umur: $umur tahun, Asal Kota: $kota")
}