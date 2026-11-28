package mahasiswa;

/**
 * Mahasiswa
 */

public class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public void updateIpk(double ipk) {
        this.ipk = ipk;
    }

    public String getNim() { return this.nim; }

    public void tampilkanInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NIM: " + this.nim);
        System.out.println("Jurusan: " + this.jurusan);
        System.out.println("IPK: " + this.ipk);
        System.out.println("Status: " + this.cekKelulusan());
        System.out.println("Predikat: " + this.hitungPredikat());
    }

    public String cekKelulusan() {
        if (this.ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    public String hitungPredikat() {
        if (this.ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (this.ipk >= 3.50 && this.ipk < 3.75) {
            return "Sangat Memuaskan";
        } else if (this.ipk >= 3.00 && this.ipk < 3.50) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

}
