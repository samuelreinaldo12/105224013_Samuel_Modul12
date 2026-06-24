class KelasTeori implements MataKuliah {
    private String nama;
    private int sks;

    public KelasTeori(String nama, int sks) {
        this.nama = nama;
        this.sks = sks;
    }
    @Override public String getNamaMK() { return nama; }
    @Override public int getSKS() { return sks; }
}