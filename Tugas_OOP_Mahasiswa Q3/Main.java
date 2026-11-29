
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Membuat Scanner untuk menerima input pengguna
        Scanner input = new Scanner(System.in);

        // Membuat array untuk menyimpan 5 mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];

        // Membuat 5 objek mahasiswa
        daftar[0] = new Mahasiswa(
            "Andi Pratama", "2440001",
            "Teknik Informatika", 3.75
        );

        daftar[1] = new Mahasiswa(
            "Budi Santoso", "2440002",
            "Sistem Informasi", 3.40
        );

        daftar[2] = new Mahasiswa(
            "Citra Lestari", "2440003",
            "Teknik Informatika", 3.90
        );

        daftar[3] = new Mahasiswa(
            "Joni Suhartono", "2440004",
            "Teknik Industri", 3.00
        );

        daftar[4] = new Mahasiswa(
            "Bulan Suci", "2440005",
            "Akuntansi", 3.20
        );

        // Menampilkan data awal seluruh mahasiswa
        System.out.println("=== Data Mahasiswa ===");

        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();

            System.out.println("Status: " +
                daftar[i].cekKelulusan());
            System.out.println("Predikat: " +
                daftar[i].hitungPredikat());
            System.out.println();
        }

        // Meminta NIM mahasiswa yang ingin diperbarui
        System.out.print(
            "Masukkan NIM mahasiswa yang ingin diupdate: "
        );

        String nimCari = input.nextLine();

        // Mencari mahasiswa berdasarkan NIM
        Mahasiswa mahasiswaDipilih = null;

        for (int i = 0; i < daftar.length; i++) {

            if (daftar[i].getNim().equals(nimCari)) {
                mahasiswaDipilih = daftar[i];
                break;
            }
        }

        // Memeriksa apakah mahasiswa ditemukan
        if (mahasiswaDipilih != null) {

            try {
                // Meminta IPK baru dari pengguna
                System.out.print("Masukkan IPK baru: ");
                double ipkBaru = input.nextDouble();

                // Memperbarui nilai IPK
                mahasiswaDipilih.updateIpk(ipkBaru);

                System.out.println(
                    "Data berhasil diperbarui!"
                );

                // Menampilkan kembali data mahasiswa
                System.out.println("\n=== Data Mahasiswa ===");

                mahasiswaDipilih.tampilkanInfo();

                System.out.println("Status: " +
                    mahasiswaDipilih.cekKelulusan());
                System.out.println("Predikat: " +
                    mahasiswaDipilih.hitungPredikat());

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                    "Error: IPK harus berupa angka."
                );
            }

        } else {

            System.out.println(
                "Mahasiswa dengan NIM tersebut tidak ditemukan!"
            );
        }

        // Menutup Scanner
        input.close();
    }
}
