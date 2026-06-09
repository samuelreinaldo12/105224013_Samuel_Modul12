class MemoriKeretaRepository implements KeretaRepository {
    private List<Kereta> daftarKereta;

    public MemoriKeretaRepository() {
        this.daftarKereta = new ArrayList<>();
        this.daftarKereta.add(new Kereta("K01", "Argo Bromo", "JKT - SBY", 50));
        this.daftarKereta.add(new Kereta("K02", "Parahyangan", "JKT - BDG", 15));
    }

    @Override
    public List<Kereta> ambilSemua() {
        return daftarKereta;
    }

    @Override
    public Kereta cariBerdasarkanKode(String kode) {
        for (Kereta k : daftarKereta) {
            if (k.getKodeKereta().equalsIgnoreCase(kode)) {
                return k;
            }
        }
        return null;
    }
}