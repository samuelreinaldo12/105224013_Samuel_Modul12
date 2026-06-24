class KelasPraktikum implements MataKuliah, OperasiPraktikum {
    private String nama;
    private int sks;

    public KelasPraktikum(String nama, int sks) {
        this.nama = nama;
        this.sks = sks;
    }
    @Override public String getNamaMK() { return nama; }
    @Override public int getSKS() { return sks; }
    @Override public void alokasiAsistenLab() { System.out.println("Asisten lab dialokasikan untuk " + nama); }
    @Override public void cekPeralatanPraktikum() { System.out.println("Peralatan dicek untuk " + nama); }
}