class TampilanJadwalView {
    private KeretaRepository repo;

    public TampilanJadwalView(KeretaRepository repo) {
        this.repo = repo;
    }

    public void cetakTabelJadwal() {
        System.out.println("=== JADWAL KERETA JAVA EXPRESS ===");
        System.out.printf("%-10s %-20s %-15s %-10s", "KODE", "NAMA KERETA", "RUTE", "SISA KURSI");
        System.out.println("-----------------------------------------------------------");
        for (Kereta k : repo.ambilSemua()) {
            System.out.printf("%-10s %-20s %-15s %-10d", k.getKodeKereta(), k.getNamaKereta(), k.getRute(), k.getSisaKursi());
        }
        System.out.println("-----------------------------------------------------------");
    }
}