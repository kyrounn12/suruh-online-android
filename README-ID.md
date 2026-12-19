# Suruh Online — proyek Android awal

Nomor WhatsApp pemilik sudah diatur ke **+62 858-1185-1530** (berdasarkan nomor yang Anda berikan).

## Cara membangun APK hanya dengan HP Android
1. Unduh ZIP proyek ini.
2. Di browser HP, buka https://github.com dan masuk atau buat akun.
3. Buat repository baru bernama `suruh-online-android` (Public atau Private).
4. Unggah isi ZIP yang sudah diekstrak ke repository. Pastikan `settings.gradle.kts`, `build.gradle.kts`, folder `app`, dan folder `.github` berada di tingkat utama repository.
5. Buka tab **Actions** di repository. Pilih workflow **Build Suruh Online APK**, lalu tekan **Run workflow**. Jika Actions meminta izin, aktifkan Actions untuk repository.
6. Setelah proses selesai berstatus hijau, buka hasil run dan unduh artifact **Suruh-Online-debug-apk**.
7. Ekstrak ZIP artifact dan pasang `app-debug.apk` di HP. Android mungkin meminta izin instal aplikasi dari sumber tersebut.

## Yang ada pada versi awal
- Nama aplikasi Suruh Online.
- Form nama, alamat, deskripsi tugas, jarak, dan catatan.
- Estimasi jasa Rp20.000 per km.
- Tombol mengirim detail order ke WhatsApp pemilik.
- Nomor WhatsApp pemilik sudah diisi.

## Catatan penting
Ini MVP awal, bukan aplikasi ojek online penuh. Jarak masih diisi manual oleh pelanggan, belum menggunakan GPS, peta, database, login, notifikasi, pembayaran dalam aplikasi, atau pelacakan langsung. Pesanan dikirim ke WhatsApp agar pemilik dapat mengonfirmasi secara pribadi. Gunakan hanya untuk pekerjaan yang legal dan aman.
