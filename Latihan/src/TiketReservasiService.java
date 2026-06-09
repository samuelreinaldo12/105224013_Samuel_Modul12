class TiketReservasiService implements ReservasiService {
    private KeretaRepository repo;

    public TiketReservasiService(KeretaRepository repo) {
        this.repo = repo;
    }

    @Override
    public void prosesPemesanan(String kodeKereta, String nik, String nama, int jumlahTiket)
            throws RuteTidakDitemukanException, TiketHabisException {
        
        if (nik.length() != 16 || !nik.matches("[0-9]+")) {
            throw new DataPenumpangTidakValidException("Format NIK salah! NIK harus tepat 16 karakter angka.");
        }

        Kereta kereta = repo.cariBerdasarkanKode(kodeKereta);
        if (kereta == null) {
            throw new RuteTidakDitemukanException("Kereta dengan kode '" + kodeKereta + "' atau rute tersebut tidak ditemukan.");
        }

        if (jumlahTiket > kereta.getSisaKursi()) {
            throw new TiketHabisException(kereta.getNamaKereta(), kereta.getSisaKursi());
        }

        kereta.setSisaKursi(kereta.getSisaKursi() - jumlahTiket);
        System.out.println("\n=== RESERVASI BERHASIL ===");
        System.out.println("Nama Penumpang : " + nama);
        System.out.println("Kereta         : " + kereta.getNamaKereta());
        System.out.println("Jumlah Tiket   : " + jumlahTiket + " kursi");
        System.out.println("Sisa kursi kini: " + kereta.getSisaKursi());
    }
}