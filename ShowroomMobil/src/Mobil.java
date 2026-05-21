public class Mobil {

    // 5 atribut
    String merk;
    String warna;
    int tahun;
    double harga;
    String platNomor;

    // Constructor 1
    public Mobil() {
        merk = "Toyota";
        warna = "Hitam";
        tahun = 2020;
        harga = 200000000;
        platNomor = "KH 1234 AA";
    }

    // Constructor 2
    public Mobil(String merk, String warna) {
        this.merk = merk;
        this.warna = warna;
    }

    // Constructor 3
    public Mobil(String merk, String warna, int tahun,
                 double harga, String platNomor) {

        this.merk = merk;
        this.warna = warna;
        this.tahun = tahun;
        this.harga = harga;
        this.platNomor = platNomor;
    }

    // Method tanpa nilai balik
    public void tampilData() {
        System.out.println("Merk       : " + merk);
        System.out.println("Warna      : " + warna);
        System.out.println("Tahun      : " + tahun);
        System.out.println("Harga      : " + harga);
        System.out.println("Plat Nomor : " + platNomor);
    }

    // Method dengan nilai balik
    public String kategoriMobil() {

        if (harga >= 500000000) {
            return "Mobil Mewah";
        } else {
            return "Mobil Biasa";
        }
    }

    // CREATE
    public void create() {

        String sql = "INSERT INTO mobil VALUES ('"
                + merk + "','"
                + warna + "',"
                + tahun + ","
                + harga + ",'"
                + platNomor + "')";

        System.out.println("SQL CREATE:");
        System.out.println(sql);
    }

    // READ
    public void read() {

        String sql = "SELECT * FROM mobil";

        System.out.println("SQL READ:");
        System.out.println(sql);
    }

    // UPDATE
    public void update() {

        String sql = "UPDATE mobil SET "
                + "warna='" + warna + "', "
                + "tahun=" + tahun + ", "
                + "harga=" + harga
                + " WHERE platNomor='"
                + platNomor + "'";

        System.out.println("SQL UPDATE:");
        System.out.println(sql);
    }

    // DELETE
    public void delete() {

        String sql = "DELETE FROM mobil WHERE platNomor='"
                + platNomor + "'";

        System.out.println("SQL DELETE:");
        System.out.println(sql);
    }
}