
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PenghitungKataHelper {

    public int hitungKata(String teks) {
        if (teks == null || teks.trim().isEmpty()) {
            return 0;
        }
        String[] kata = teks.trim().split("\\s+");
        return kata.length;
    }

    public int hitungKarakterSpasi(String teks) {
        return teks.length();
    }

    public int hitungKarakterNoSpasi(String teks) {
        return teks.replaceAll("\\s", "").length();
    }

    public int hitungKalimat(String teks) {
        if (teks.trim().isEmpty()) {
            return 0;
        }

        // Jika teks mengandung tanda baca
        if (teks.matches(".*[.!?].*")) {
            String[] kalimat = teks.trim().split("[.!?]+");
            return kalimat.length;
        } else {
            // Jika tidak ada tanda baca, gunakan pemisah baris
            String[] kalimat = teks.trim().split("\\r?\\n+");
            return kalimat.length;
        }
    }

    public int hitungParagraf(String teks) {
        if (teks.trim().isEmpty()) {
            return 0;
        }
        String[] paragraf = teks.trim().split("\\r?\\n+");
        return paragraf.length;
    }

    public int cariKemunculanKata(String teks, String kataCari) {
        if (kataCari.trim().isEmpty()) {
            return 0;
        }
        String[] kata = teks.toLowerCase().split("\\s+");
        int count = 0;
        for (String k : kata) {
            if (k.equals(kataCari.toLowerCase())) {
                count++;
            }
        }
        return count;
    }

    public void simpanKeFile(String teks, String hasil, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("Teks:\n" + teks + "\n\nHasil Perhitungan:\n" + hasil);
        }
    }
}
