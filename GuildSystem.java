import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // SET : MENYIMPAN ID UNIK
        // =========================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // ID duplikat otomatis diabaikan oleh HashSet

        // =========================
        // LIST : RIWAYAT LOGIN
        // =========================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // =========================
        // MAP : DATA JOB MEMBER
        // =========================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // =========================
        // OUTPUT PROGRAM
        // =========================

        // Menampilkan jumlah ID unik
        System.out.println("Jumlah Registered ID : " + registeredID.size());

        // Menampilkan isi login history
        System.out.println("\nLogin History:");
        for (String history : loginHistory) {
            System.out.println(history);
        }

        // Mengambil job milik member dengan ID A02 dari HashMap
        System.out.println("\nJob A02 : " + memberJob.get("A02"));
    }
}