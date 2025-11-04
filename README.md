# Program Ekspedisi Barang
Program ini dibuat menggunakan bahasa pemrograman Java dan berfungsi untuk menghitung biaya pengiriman paket berdasarkan berat, jarak tempuh, dan volume paket. 
1. Input Data Paket
Program meminta pengguna untuk memasukkan:
- Berat paket dalam kilogram (berat)
- Jarak tempuh pengiriman dalam kilometer (jarak)
- Dimensi paket: panjang, lebar, dan tinggi dalam sentimeter (panjang, lebar, tinggi)
2. Menghitung Volume Paket
Volume dihitung dengan rumus:
volume = panjang × lebar × tinggi
Satuan volume adalah cm³.
3. Menentukan Biaya per Kg
Biaya pengiriman per kilogram ditentukan berdasarkan jarak:
- Jika jarak ≤ 10 km → Rp 4.250 per kg
- Jika jarak > 10 km → Rp 6.000 per kg
4. Menghitung Biaya Utama
Biaya utama dihitung dari berat paket dan tarif per kg:
biayaUtama = berat × biayaPerKg
5. Menghitung Biaya Tambahan
Jika volume paket lebih dari 100 cm³, maka dikenakan biaya tambahan sebesar Rp 50.000:
biayaTambahan = (volume > 100) ? 50000 : 0
6. Menghitung Total Biaya
Total biaya pengiriman adalah hasil penjumlahan dari biaya utama dan biaya tambahan:
totalBiaya = biayaUtama + biayaTambahan
7. Menampilkan Rincian Biaya
Program mencetak semua informasi dan hasil perhitungan ke layar dalam format yang rapi dan mudah dibaca.
<img width="428" height="462" alt="Screenshot 2025-11-04 121405" src="https://github.com/user-attachments/assets/abfbb813-7416-4acd-87b9-bff64749a511" />


