import java.util.List;
import java.util.ArrayList;

class SistemKRSManager {
    private DatabaseConnection dbConnection;
    private StrategiUKT skemaUKT;
    private PDFGenerator pdfGenerator;
    private List<MataKuliah> daftarDiambil;

    public SistemKRSManager(DatabaseConnection dbConnection, StrategiUKT skemaUKT) {
        this.dbConnection = dbConnection;
        this.skemaUKT = skemaUKT;
        this.pdfGenerator = new PDFGenerator();
        this.daftarDiambil = new ArrayList<>();
    }

    public void ambilMataKuliah(MataKuliah mk) {
        daftarDiambil.add(mk);
        System.out.println("Berhasil mengambil: " + mk.getNamaMK());
    }

    public void prosesKRS(String idMahasiswa) {
        int totalSks = 0;
        for (MataKuliah mk : daftarDiambil) {
            totalSks += mk.getSKS();
        }
        
        double tagihan = skemaUKT.hitungUKT(totalSks);
        System.out.println("Total Tagihan UKT: Rp" + tagihan);
        
        pdfGenerator.cetakDrafKRS(idMahasiswa + " dengan " + totalSks + " SKS");
        dbConnection.simpanDataKRS(idMahasiswa);
    }
}