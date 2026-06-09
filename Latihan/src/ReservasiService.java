interface ReservasiService {
    void prosesPemesanan(String kodeKereta, String nik, String nama, int jumlahTiket) 
            throws RuteTidakDitemukanException, TiketHabisException;
}