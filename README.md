# GUI_OOP_YourPets_Database

Aplikasi desktop Java Swing berbasis OOP yang terhubung ke database MySQL/MariaDB (XAMPP) menggunakan pola **DAO**, **JDBC**, **transaksi eksplisit**, dan **thread asynchronous** agar UI tetap responsif.

## Fitur Utama
- **CRUD Data Hewan (`Main.java` & `dao/HewanDao.java`):** Tambah, lihat, ubah, dan hapus data hewan (`id`, `jenis`, `nama`, `kelamin`, `umur`, `vaksin`, `sudah_dicek`, `cek_data`).
- **JDBC & Transaksi:** Koneksi via `dao/DBUtil.java`, query memakai `PreparedStatement` dan `ResultSet`, serta transaksi eksplisit (`setAutoCommit(false)`, `commit()`, `rollback()`, dan `getGeneratedKeys()`).
- **Eksekusi Asynchronous:** Operasi database dijalankan di background thread agar EDT Swing tidak freeze, lalu pembaruan komponen UI dan status label dikembalikan lewat `SwingUtilities.invokeLater`.

## Struktur Project
- `Main.java` — GUI Swing, state tombol/status, dan pemanggilan async ke DAO.
- `dao/DBUtil.java` — Pengaturan koneksi JDBC ke database MySQL/MariaDB.
- `dao/HewanDao.java` — Implementasi CRUD dan transaksi tabel `hewan`.
- `lib/mysql-connector-j-26.10.0.jar` — Driver MySQL Connector/J.

## Persiapan Database (XAMPP)
1. Jalankan **Apache & MySQL/MariaDB** di XAMPP.
2. Buat database `peliharaan_db` dan tabel `hewan` sesuai kolom yang dipakai `HewanDao`:
   - `id` (INT, AUTO_INCREMENT, PRIMARY KEY)
   - `jenis` (VARCHAR)
   - `nama` (VARCHAR)
   - `kelamin` (VARCHAR)
   - `umur` (INT)
   - `vaksin` (BOOLEAN)
   - `sudah_dicek` (BOOLEAN)
   - `cek_data` (VARCHAR)
3. Sesuaikan kredensial koneksi (`URL`, `USER`, `PASSWORD`) di `dao/DBUtil.java` bila berbeda.

## Cara Compile & Jalankan (Windows PowerShell)
Dari folder root project:

```powershell
javac -cp ".;lib\mysql-connector-j-26.10.0.jar" dao\*.java *.java
java -cp ".;lib\mysql-connector-j-26.10.0.jar" Main

## Screenshot
<img width="810" height="1080" alt="Screenshot 2026-12-23 155852" src="https://github.com/user-attachments/assets/48cca37a-edc4-4f78-b0f9-f5e84edffdf5" />
<img width="1171" height="803" alt="Screenshot 2026-12-23 155816" src="https://github.com/user-attachments/assets/a8059ea9-e1f8-4c22-8e37-72d830e35637" />

