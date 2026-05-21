public class MobilSport extends Mobil {

    // 2 atribut tambahan
    int topSpeed;
    String turbo;

    // Constructor
    public MobilSport(String merk, String warna,
                      int tahun, double harga,
                      String platNomor,
                      int topSpeed, String turbo) {

        super(merk, warna, tahun, harga, platNomor);

        this.topSpeed = topSpeed;
        this.turbo = turbo;
    }

    // Method tambahan 1
    public void infoKecepatan() {

        System.out.println("Top Speed : "
                + topSpeed + " km/jam");
    }

    // Method tambahan 2
    public String statusTurbo() {

        return "Turbo : " + turbo;
    }
}