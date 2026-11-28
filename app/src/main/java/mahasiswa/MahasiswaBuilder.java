package mahasiswa;

import java.util.Scanner;


/**
 * MahasiswaBuilder
 */

public class MahasiswaBuilder {
    private Scanner scanner;

    MahasiswaBuilder() {
        this.scanner = new Scanner(System.in);
    }

    public Mahasiswa build() {
        String name = SafeCall.call(() -> {
            System.out.print("Masukkan Nama: ");
            String i = scanner.nextLine();
            return i;
        });

        String nim = SafeCall.call(() -> {
            System.out.print("Masukkan NIM: ");
            String i = scanner.nextLine();
            return i;
        });

        String jurusan = SafeCall.call(() -> {
            System.out.print("Masukkan Jurusan: ");
            String i = scanner.nextLine();
            return i;
        });

        Double ipk = SafeCall.call(() -> {
            System.out.print("Masukkan IPK: ");

            Double i = scanner.nextDouble();

            if(i < 0 || i > 4) {
                throw new RuntimeException("invalid input");
            }
            return i;
        });

        // Clean the remaining text in case the program is run in a loop
        scanner.nextLine();

        return new Mahasiswa(name, nim, jurusan, ipk);
    }

    public void close() {
        if(this.scanner != null) {
            this.scanner.close();
        }
    }
}
