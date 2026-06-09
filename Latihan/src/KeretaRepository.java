interface KeretaRepository {
    List<Kereta> ambilSemua();
    Kereta cariBerdasarkanKode(String kode);
}