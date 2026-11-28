## QUESTION 1
Soal 1: Pembuatan Class dan Object (Bobot 30%)
Buatlah program Java yang melakukan hal berikut:
1. Buat kelas Mahasiswa dengan atribut:
```java
    String nama
    String nim
    String jurusan
    double ipk
```                   
2. Tambahkan constructor untuk menginisialisasi data mahasiswa.
3. Buat method tampilkanInfo() untuk menampilkan data mahasiswa.
4. Buat 5 objek mahasiswa dengan data berbeda dan tampilkan seluruh informasinya di konsol.

### Hasil

![Hasil Question 1](images/QUESTION-1.png)


## QUESTION 2
1. Ubah atribut ipk menjadi private.
2. Buat getter dan setter untuk mengakses serta memperbarui nilai ipk.
3. Tambahkan method cekKelulusan() untuk menampilkan status kelulusan:
    - IPK ≥ 3.00 → Lulus
    -  IPK < 3.00 → Belum Lulus
4. Tambahkan method updateIpk(double ipkBaru) untuk memperbarui IPK salah satu mahasiswa berdasarkan input pengguna.
5. Setelah IPK diperbarui, tampilkan kembali informasi mahasiswa dan status kelulusannya.
![Hasil Question 2](images/QUESTION-2.png)

## QUESTION 3
Tambahkan method `hitungPredikat()` untuk menentukan predikat akademik mahasiswa berdasarkan nilai IPK, dengan ketentuan berikut:

| Rentang IPK       | Predikat            |
|-------------------|---------------------|
| IPK ≥ 3.75        | Dengan Pujian       |
| 3.50 ≤ IPK < 3.75 | Sangat Memuaskan    |
| 3.00 ≤ IPK < 3.50 | Memuaskan           |
| IPK < 3.00        | Perlu Perbaikan     |

Tampilkan hasil predikat bersama dengan data mahasiswa.

![Hasil Question 3](images/QUESTION-3.png)
