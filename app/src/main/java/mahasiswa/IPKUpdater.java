package mahasiswa;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * IPKUpdater
 */

public class IPKUpdater {
    public void run(ArrayList<Mahasiswa> database, Scanner scanner) {
        Mahasiswa dataForUpdate = null;

        while (dataForUpdate == null) {
            String nim = SafeCall.call(() -> {
                System.out.println("Masukkan NIM mahasiswa yang ingin diupdate:");
                String i = scanner.nextLine();
                return i;
            });

            dataForUpdate = database.stream().
                filter(m -> m.getNim().equals(nim)).
                findFirst().
                orElse(null);

            if (dataForUpdate == null) {
                System.out.println("Data tidak ditemukan!");
            }
        }

        Double ipk = SafeCall.call(() -> {
            System.out.print("Masukkan IPK: ");

            Double i = scanner.nextDouble();

            if(i < 0 || i > 4) {
                throw new RuntimeException("invalid input");
            }
            return i;
        });

        dataForUpdate.updateIpk(ipk);
        System.out.println("Data berhasil diperbarui!");
    }
}
