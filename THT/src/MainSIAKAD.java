public class MainSIAKAD {
    public static void main(String[] args) {
        DatabaseConnection db = new CloudNoSQLConnection(); 
  
        StrategiUKT skemaMBKM = new UKTMBKM();

        SistemKRSManager krsManager = new SistemKRSManager(db, skemaMBKM);

        System.out.println("--- SIMULASI PENGISIAN KRS ---");
        MataKuliah pbo = new KelasTeori("Pemrograman Berorientasi Objek", 3);
        KelasPraktikum labPbo = new KelasPraktikum("Praktikum PBO", 1);
        
        labPbo.cekPeralatanPraktikum(); 

        krsManager.ambilMataKuliah(pbo);
        krsManager.ambilMataKuliah(labPbo);

        System.out.println("\n--- PROSES FINALISASI ---");
        krsManager.prosesKRS("105224013");
    }
}