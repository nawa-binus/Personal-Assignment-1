package mahasiswa;

import java.util.ArrayList;

/**
 * MahasiswaInputter
 */
public class MahasiswaInputer {
    private MahasiswaBuilder builder;

    MahasiswaInputer() {
        this.builder = new MahasiswaBuilder();
    }

    public void input(ArrayList<Mahasiswa> database, int quantity ) {
        for(int i = 0; i < quantity; i++) {
            Mahasiswa m = this.builder.build();
            database.add(m);
            clearScreen();
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
