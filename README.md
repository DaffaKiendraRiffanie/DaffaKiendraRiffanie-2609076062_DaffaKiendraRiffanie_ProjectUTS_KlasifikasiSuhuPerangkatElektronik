PROJECT UTS PERORANGAN — MATA KULIAH ALGORITMA PEMROGRAMAN
==========================================================
Project pengganti uts membuat program Klasifikasi Suhu Perangkat Elektronik, Nama : Daffa Kiendra Riffanie, NIM : 2609076062

Studi Kasus

Program Klasifikasi Suhu Perangkat Elektronik adalah aplikasi berbasis teks (konsol) yang ditulis dengan bahasa Java. Tugasnya menilai kondisi suatu perangkat elektronik, seperti laptop, prosesor, atau adaptor, dari suhu kerjanya. Pengguna memasukkan nama perangkat dan suhunya dalam derajat Celsius. Program lalu menggolongkan kondisinya ke dalam empat kategori. Suhu di bawah 20 derajat masuk kategori Dingin, mulai 20 sampai di bawah 60 derajat Normal, mulai 60 sampai di bawah 80 derajat Waspada, dan 80 derajat ke atas Kritis. Setiap kategori punya saran, misalnya memeriksa lingkungan perangkat, membersihkan ventilasi, atau mematikan perangkat segera. Dalam studi kasus ini, program berfungsi sebagai alat bantu sederhana untuk memantau risiko panas berlebih sebelum perangkat rusak.

Program dijalankan lewat menu bernomor 0 sampai 6 yang terus berulang sampai pengguna memilih keluar. Menu pertama menerima satu data suhu, dan menu kedua menerima beberapa data sekaligus, maksimal 50 data sekali input. Menu ketiga menampilkan seluruh riwayat dalam bentuk tabel. Menu kelima menyaring riwayat berdasarkan kategori tertentu. Menu keempat membuat laporan statistik berisi jumlah data, suhu rata-rata, suhu tertinggi dan terendah beserta nama perangkatnya, jumlah dan persentase tiap kategori, kategori dominan, status keseluruhan dari rata-rata, serta peringatan jika ada data Kritis. Menu keenam menghapus semua data. Di balik tampilan itu, program memakai daftar (`ArrayList`) untuk menyimpan riwayat, tipe `enum` untuk menyimpan kategori beserta label dan sarannya, dan validasi input yang menolak angka di luar rentang -50 sampai 150 derajat. Input suhu juga boleh memakai koma desimal.

Program ini punya beberapa kekurangan. Datanya hanya disimpan di memori, jadi semua riwayat hilang begitu program ditutup. Suhu juga harus diketik manual dan tidak dibaca langsung dari sensor perangkat. Batas klasifikasi dipukul rata untuk semua jenis perangkat, padahal suhu aman prosesor, baterai, dan adaptor berbeda-beda. Status keseluruhan diambil dari rata-rata, sehingga satu data Kritis bisa tertutup oleh banyak data Normal, walaupun peringatan terpisah tetap muncul. Program juga belum bisa mengubah atau menghapus satu data tertentu, hanya menghapus semuanya sekaligus. Selain itu, riwayat tidak mencatat waktu pengukuran dan belum bisa diekspor ke file. Tampilannya masih konsol tanpa grafik, sehingga kurang nyaman untuk memantau tren suhu dari waktu ke waktu.

Latar Belakang

Perangkat elektronik seperti laptop, ponsel, dan komputer kini dipakai hampir setiap hari untuk belajar, bekerja, maupun hiburan. Saat bekerja, komponen di dalamnya, terutama prosesor, kartu grafis, dan baterai, menghasilkan panas. Jika panas itu tidak dibuang dengan baik, suhu perangkat terus naik. Akibatnya kinerja turun, komponen lebih cepat aus, dan dalam kondisi terburuk perangkat bisa rusak permanen. Penyebab kenaikan suhu bermacam-macam, misalnya ventilasi yang tertutup debu, beban kerja yang terlalu berat, atau lingkungan yang terlalu panas.

Masalahnya, banyak pengguna tidak tahu apakah suhu perangkatnya masih aman. Angka suhu memang bisa dilihat, tetapi tidak semua orang paham angka itu normal atau sudah berbahaya. Akibatnya perawatan sering baru dilakukan setelah perangkat bermasalah, bukan sebelumnya. Karena itu dibutuhkan cara sederhana untuk mengubah angka suhu menjadi kategori yang mudah dipahami, lengkap dengan saran tindakan. Pencatatan beberapa pembacaan sekaligus juga membantu untuk melihat kondisi perangkat secara keseluruhan.

Dari kebutuhan itu dibuat program Klasifikasi Suhu Perangkat Elektronik. Program ini menggolongkan suhu ke dalam empat kategori, yaitu Dingin, Normal, Waspada, dan Kritis, lalu menampilkan saran yang sesuai. Program ini juga menyimpan riwayat pembacaan dan membuat laporan statistik. Studi kasus ini sekaligus menjadi latihan penerapan konsep dasar pemrograman, yaitu percabangan, perulangan, validasi input, penyimpanan data dalam daftar, dan pemisahan program ke dalam beberapa fungsi.

ALGORITMA

Ini versi yang lebih ringkas, 33 langkah, dengan semua fitur tetap ada.

## Algoritma Klasifikasi Suhu Perangkat

1. Mulai.
2. Tetapkan konstanta: BATAS_NORMAL = 20, BATAS_WASPADA = 60, BATAS_KRITIS = 80, SUHU_MIN = -50, SUHU_MAX = 150.
3. Siapkan daftar riwayat yang masih kosong. Tiap data berisi nama perangkat, suhu, dan kategori.
4. Tampilkan menu satu kali: 1 Input satu data, 2 Input beberapa data, 3 Tampilkan riwayat, 4 Laporan statistik, 5 Filter kategori, 6 Hapus semua data, 0 Keluar.
5. Tampilkan "Pilih menu (0-6, Enter = tampilkan menu)" dan baca input. Jika kosong, tampilkan menu lagi lalu ulangi langkah 5. Jika bukan angka bulat 0-6, tampilkan "Input tidak valid" lalu ulangi langkah 5. Jika valid, simpan sebagai pilihan.
6. Cabang berdasarkan pilihan: 1 ke langkah 7, 2 ke langkah 13, 3 ke langkah 16, 4 ke langkah 22, 5 ke langkah 29, 6 ke langkah 30, 0 ke langkah 31.
7. Baca nama perangkat. Jika kosong, isi dengan "Perangkat-" ditambah (jumlah riwayat + 1).
8. Baca suhu dan ganti koma dengan titik. Jika bukan angka atau di luar -50 sampai 150, tampilkan "Suhu tidak valid, masukkan angka -50 sampai 150" lalu ulangi langkah 8.
9. Tentukan kategori: jika suhu < 20 maka DINGIN. Jika tidak, jika suhu < 60 maka NORMAL. Jika tidak, jika suhu < 80 maka WASPADA. Jika tidak, maka KRITIS.
10. Tambahkan (nama, suhu, kategori) ke riwayat.
11. Tampilkan nama, suhu, kategori dalam huruf besar, dan saran kategori tersebut.
12. Jika langkah 7-11 dipanggil dari menu 2, lanjut ke langkah 15. Jika tidak, lompat ke langkah 32.
13. Baca jumlah data n. Ulangi sampai n adalah bilangan bulat 1-50, dan tampilkan pesan tidak valid jika salah. Set i = 1.
14. Tampilkan "Data ke-i dari n", lalu kembali ke langkah 7.
15. Tambah i = i + 1. Jika i ≤ n, kembali ke langkah 14. Jika tidak, tampilkan "n data berhasil diproses" lalu lompat ke langkah 32.
16. Jika riwayat kosong, tampilkan "Belum ada data" lalu lompat ke langkah 32.
17. Cetak header tabel (No, Perangkat, Suhu, Kategori) dan garis pemisah. Set tampil = 0 dan i = 1.
18. Ambil data ke-i. Jika filter aktif dan kategori data tidak sama dengan filter, lompat ke langkah 20.
19. Cetak nomor i, perangkat, suhu, dan kategori. Tambah tampil = tampil + 1.
20. Tambah i = i + 1. Jika i ≤ jumlah riwayat, kembali ke langkah 18.
21. Cetak garis dan "Jumlah data ditampilkan: tampil", matikan filter, lalu lompat ke langkah 32.
22. Jika riwayat kosong, tampilkan "Belum ada data untuk dilaporkan" lalu lompat ke langkah 32.
23. Set total = 0, tertinggi dan terendah = data pertama, dan penghitung tiap kategori = 0.
24. Untuk setiap data p di riwayat: tambahkan suhu p ke total. Jika suhu p > suhu tertinggi, maka tertinggi = p. Jika suhu p < suhu terendah, maka terendah = p. Tambah penghitung kategori p sebanyak 1.
25. Hitung n = jumlah data dan rata = total / n. Tampilkan jumlah data, rata-rata, serta suhu tertinggi dan terendah beserta nama perangkatnya.
26. Set dominan = DINGIN. Untuk setiap kategori k, hitung persen = 100 × jumlah[k] / n. Tampilkan label, jumlah, persen, dan "#" sebanyak persen / 5. Jika jumlah[k] > jumlah[dominan], maka dominan = k.
27. Tentukan status dari nilai rata dengan aturan langkah 9. Tampilkan kategori dominan, status keseluruhan, dan saran status.
28. Jika jumlah KRITIS > 0, tampilkan peringatan beserta jumlah data kritis. Lalu lompat ke langkah 32.
29. Tampilkan daftar 1 Dingin, 2 Normal, 3 Waspada, 4 Kritis. Baca pilihan sampai bilangan bulat 1-4, aktifkan filter ke kategori tersebut, lalu lompat ke langkah 16.
30. Simpan jumlah = banyak data di riwayat, kosongkan riwayat, tampilkan "jumlah data berhasil dihapus", lalu lompat ke langkah 32.
31. Tampilkan "Terima kasih, program selesai." lalu lompat ke langkah 33.
32. Jika pilihan ≠ 0, kembali ke langkah 5.
33. Selesai.

FLOWCHART
<img width="2569" height="2622" alt="FLOWCHART_UTS drawio" src="https://github.com/user-attachments/assets/313da44e-67a5-47b5-a9cf-784a6dee6733" />

