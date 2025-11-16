package model;

public class Resep {
    private String nama;
    private String kategori;
    private String bahan;
    private String langkah;

    public Resep(String nama, String kategori, String bahan, String langkah) {
        this.nama = nama;
        this.kategori = kategori;
        this.bahan = bahan;
        this.langkah = langkah;
    }

    // Getter & Setter (Encapsulation)
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String getBahan() { return bahan; }
    public void setBahan(String bahan) { this.bahan = bahan; }

    public String getLangkah() { return langkah; }
    public void setLangkah(String langkah) { this.langkah = langkah; }

    // Polymorphism
    public String tampilkanInfo() {
        return "Nama: " + nama + "\nKategori: " + kategori +
               "\nBahan:\n" + bahan + "\nLangkah:\n" + langkah;
    }
}
