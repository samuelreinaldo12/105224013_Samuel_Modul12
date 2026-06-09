public class Main {
    public static void main(String[] args) {
        SistemReservasi sistem = new SistemReservasi();
        Scanner scanner = new Scanner(System.in);
        int pilihan = 0;

        try {
            while (pilihan != 3) {
                System.out.println("=================================");
                System.out.println("   SISTEM RESERVASI JAVA EXPRESS ");
                System.out.println("=================================");
                System.out.println("1. Lihat Jadwal Kereta");
                System.out.println("2. Pesan Tiket Kereta");
                System.out.println("3. Keluar");
                System.out.print("Pilih menu (1-3): ");

                try {
                    pilihan = scanner.nextInt();
                    scanner.nextLine(); 

                    switch (pilihan) {
                        case 1:
                            sistem.tampilkanJadwal();
                            break;
                        case 2:
                            System.out.print("Masukkan Kode Kereta: ");
                            String kode = scanner.nextLine();
                            System.out.print("Masukkan NIK Penumpang: ");
                            String nik = scanner.nextLine();
                            System.out.print("Masukkan Nama Penumpang: ");
                            String nama = scanner.nextLine();
                            System.out.print("Masukkan Jumlah Tiket: ");
                            int jumlah = scanner.nextInt();
                            scanner.nextLine(); 

                            sistem.pesanTiket(kode, nik, nama, jumlah);
                            break;
                        case 3:
                            System.out.println("Sedang menutup sistem reservasi...");
                            break;
                        default:
                            System.out.println("Pilihan menu tidak valid! Silakan pilih 1, 2, atau 3.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input harus berupa angka!");
                    scanner.nextLine(); 
                } catch (DataPenumpangTidakValidException e) {
                    System.out.println("Gagal Gara-gara Data Penumpang: " + e.getMessage());
                } catch (RuteTidakDitemukanException e) {
                    System.out.println("Gagal Gara-gara Rute: " + e.getMessage());
                } catch (TiketHabisException e) {
                    System.out.println("Gagal Gara-gara Tiket: " + e.getMessage());
                    System.out.println("Detail Kereta: " + e.getNamaKereta() + " | Sisa Kursi Tersedia: " + e.getSisaKursi());
                }
            }
        } finally {
            System.out.println("=================================");
            System.out.println("Terima kasih telah menggunakan JAVA EXPRESS!");
            System.out.println("=================================");
            scanner.close();
        }
    }
}