# 2609076056_Ainur-fazri-Putra-Nursalam
Kalkulator_Pengisian_EV


Studi Kasus
Seorang pengguna baru membeli sebuah mobil listrik berbaterai 60 kWh yang ia gunakan untuk berangkat kerja setiap hari. Ia berencana memasang charger di rumah dan ingin mengetahui kebutuhan energi, lama pengisian, biaya listrik bulanan, serta jarak yang bisa ditempuh sebelum mobil harus diisi ulang. Karena belum paham cara menghitungnya, pengguna tersebut menggunakan program Kalkulator Pengisian Daya EV Premium dengan data efisiensi charger 90%, daya charger rumah 7,4 kW, daya charger umum 50 kW, tarif listrik Rp 1.500 per kWh, dan konsumsi kendaraan 15 kWh per 100 km.
Pada perhitungan pertama (Menu 1), pengguna memasukkan level baterai awal 20% dan target 80%. Program menghitung energi yang masuk ke baterai sebesar 36 kWh, dan dengan efisiensi charger 90% energi yang diambil dari listrik menjadi 40 kWh, sehingga masuk kategori pengisian sedang. Selanjutnya (Menu 2), energi 40 kWh tersebut dihitung lama pengisiannya. Dengan charger rumah 7,4 kW, pengisian membutuhkan 5 jam 24 menit dan tergolong medium charging (AC), sehingga cocok dilakukan semalam. Dengan charger umum 50 kW, pengisian hanya membutuhkan 48 menit dan tergolong fast charging (DC).
Untuk perencanaan biaya (Menu 3), pengguna mengisi daya sebanyak 12 kali dalam sebulan dengan energi 40 kWh setiap kali pengisian. Program menghitung total energi 480 kWh dengan biaya listrik Rp 720.000 per bulan. Kemudian (Menu 4), program menghitung jarak tempuh dari energi baterai yang tersedia sebesar 48 kWh, yaitu 80% dari kapasitas baterai. Dengan konsumsi 15 kWh per 100 km, mobil dapat menempuh sekitar 320 km. Seluruh hasil tersebut sudah dicocokkan dengan perhitungan manual dan hasilnya sama.
Program juga diuji dengan input yang salah. Saat kapasitas baterai diisi -5, program menolak dengan pesan nilai tidak boleh negatif, dan saat diisi huruf program meminta angka. Level target 120% ditolak karena persentase tidak boleh lebih dari 100, dan konsumsi kendaraan 0 ditolak karena nilai tidak boleh nol. Dari studi kasus ini dapat disimpulkan bahwa program mampu membantu pengguna merencanakan pengisian, biaya, dan jarak tempuh kendaraan listrik dengan hasil yang akurat serta aman dari input yang tidak valid.

Latar Belakang
Kendaraan listrik (electric vehicle/EV) semakin banyak digunakan sebagai alternatif kendaraan berbahan bakar minyak. Berbeda dengan kendaraan konvensional, kendaraan listrik membutuhkan proses pengisian daya baterai yang bergantung pada kapasitas baterai, level baterai, efisiensi charger, dan daya charger yang digunakan. Setiap kombinasi tersebut menghasilkan kebutuhan energi, lama pengisian, dan biaya yang berbeda-beda.
Namun, masih banyak pengguna yang belum memahami cara menghitung kebutuhan energi pengisian, lama waktu pengisian, perkiraan biaya listrik bulanan, serta jarak tempuh yang dapat dicapai kendaraan. Padahal, perhitungan tersebut penting untuk merencanakan perjalanan dan memperkirakan pengeluaran. Oleh karena itu, diperlukan sebuah program yang dapat membantu pengguna melakukan perhitungan tersebut dengan mudah, cepat, dan praktis.
Berdasarkan permasalahan tersebut, dibuatlah program Kalkulator Pengisian Daya EV Premium menggunakan bahasa pemrograman Java. Program ini dirancang untuk membantu pengguna melakukan empat jenis perhitungan, yaitu menghitung kebutuhan energi pengisian berdasarkan kapasitas baterai, level awal, level target, dan efisiensi charger; menghitung waktu pengisian berdasarkan energi dan daya charger; menghitung biaya pengisian bulanan berdasarkan jumlah pengisian, energi, dan tarif listrik; serta menghitung estimasi jarak tempuh berdasarkan energi baterai dan konsumsi kendaraan.
Program ini dilengkapi dengan menu interaktif yang memungkinkan pengguna memilih jenis perhitungan sesuai kebutuhan. Selain itu, terdapat fitur validasi input untuk memastikan data yang dimasukkan berupa angka, tidak bernilai negatif, tidak melebihi batas maksimum, dan persentase tidak lebih dari 100. Khusus untuk perhitungan waktu dan jarak tempuh, program juga memeriksa agar nilai pembagi tidak bernilai nol.
Dengan adanya program ini, diharapkan pengguna dapat melakukan perhitungan pengisian kendaraan listrik secara lebih efisien, memahami hubungan antara kapasitas baterai, daya charger, energi, dan biaya, serta memperkirakan biaya pemakaian listrik berdasarkan data yang dimasukkan.

Algoritma
1. Algoritma Program Utama
1.	Mulai.
2.	Inisialisasi Scanner untuk menerima input pengguna.
3.	Tampilkan header dan menu utama kalkulator pengisian daya EV.
4.	Masukkan pilihan menu dari 1 sampai 6.
5.	Periksa apakah input berupa bilangan bulat.
6.	Jika input bukan angka, tampilkan pesan kesalahan dan minta pengguna memasukkan pilihan kembali.
7.	Jika input berupa angka, proses pilihan menggunakan percabangan:
-	Pilihan 1: Menghitung kebutuhan energi pengisian.
-	Pilihan 2: Menghitung waktu pengisian.
-	Pilihan 3: Menghitung biaya pengisian bulanan.
-	Pilihan 4: Menghitung estimasi jarak tempuh.
-	Pilihan 5: Menampilkan informasi program.
-	Pilihan 6: Keluar dari program.
-	Pilihan lainnya: Tampilkan pesan pilihan tidak tersedia.
8.	Jika pilihan bukan 6, tampilkan perintah untuk menekan ENTER.
9.	Kembali ke menu utama.
10.	Ulangi proses sampai pengguna memilih menu 6.
11.	Selesai.
 	
2. Algoritma Menghitung Kebutuhan Energi Pengisian (Menu 1)
1.	Mulai.
2.	Masukkan kapasitas baterai (kWh).
3.	Masukkan level baterai awal (%).
4.	Masukkan level baterai target (%).
5.	Masukkan efisiensi charger (%).
6.	Validasi input agar berupa angka, tidak negatif, tidak melebihi batas maksimum, persentase tidak lebih dari 100, dan target lebih besar dari level awal.
7.	Hitung energi masuk ke baterai: E baterai = Kapasitas × (Target − Awal) / 100.
8.	Hitung energi dari listrik: E listrik = E baterai / Efisiensi.
9.	Tentukan kategori energi:
-	Jika energi kurang dari 10 kWh, kategori rendah.
-	Jika energi kurang dari atau sama dengan 40 kWh, kategori sedang.
-	Jika energi lebih dari 40 kWh, kategori tinggi.
10.	Tampilkan hasil perhitungan dan kategori.
11.	Kembali ke menu utama.
12.	Selesai.
 	
3. Algoritma Menghitung Waktu Pengisian (Menu 2)
1.	Mulai.
2.	Masukkan energi yang akan diisi (kWh).
3.	Masukkan daya charger (kW).
4.	Validasi input. Daya charger tidak boleh nol.
5.	Hitung waktu pengisian menggunakan rumus t = E / P.
6.	Ubah hasil menjadi satuan jam dan menit.
7.	Tentukan jenis charger:
-	Jika daya kurang dari 7 kW, slow charging.
-	Jika daya kurang dari atau sama dengan 22 kW, medium charging (AC).
-	Jika daya lebih dari 22 kW, fast charging (DC).
8.	Tampilkan waktu pengisian dan jenis charger.
9.	Kembali ke menu utama.
10.	Selesai.
 	
4. Algoritma Menghitung Biaya Pengisian Bulanan (Menu 3)
1.	Mulai.
2.	Masukkan jumlah pengisian per bulan (1–31).
3.	Masukkan energi per pengisian (kWh).
4.	Masukkan tarif listrik (Rp/kWh).
5.	Validasi seluruh input.
6.	Hitung total energi menggunakan rumus E total = energi per pengisian × jumlah pengisian.
7.	Hitung biaya menggunakan rumus Biaya = E total × Tarif.
8.	Tampilkan jumlah pengisian, total energi, tarif listrik, dan total biaya.
9.	Kembali ke menu utama.
10.	Selesai.
11.	
5. Algoritma Menghitung Estimasi Jarak Tempuh (Menu 4)
1.	Mulai.
2.	Masukkan energi baterai yang tersedia (kWh).
3.	Masukkan konsumsi kendaraan (kWh/100 km).
4.	Validasi input energi dan konsumsi.
5.	Periksa apakah konsumsi bernilai nol.
6.	Jika konsumsi nol, tampilkan pesan kesalahan dan minta input kembali.
7.	Jika konsumsi tidak nol, hitung jarak menggunakan rumus Jarak = E / Konsumsi × 100.
8.	Tampilkan hasil jarak tempuh dalam kilometer.
9.	Kembali ke menu utama.
10.	Selesai.
11.	
6. Algoritma Informasi Program (Menu 5)
1.	Mulai.
2.	Tampilkan nama program.
3.	Tampilkan versi program.
4.	Tampilkan bahasa pemrograman.
5.	Tampilkan informasi pembuat dan tanggal rilis.
6.	Tampilkan daftar fitur program.
7.	Tampilkan rumus-rumus perhitungan.
8.	Kembali ke menu utama.
9.	Selesai.
10.	
7. Algoritma Keluar (Menu 6)
1.	Mulai.
2.	Tampilkan pesan terima kasih.
3.	Tutup Scanner.
4.	Selesai.


Flowchart
<img width="550" height="745" alt="image" src="https://github.com/user-attachments/assets/052923b6-b3f4-490b-8935-b338e50a65f9" />
