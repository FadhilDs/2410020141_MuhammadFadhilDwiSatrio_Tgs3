public class Main {

    public static void main(String[] args) {

        // Object constructor 1
        Mobil mobil1 = new Mobil();

        System.out.println("=== MOBIL 1 ===");
        mobil1.tampilData();
        System.out.println(mobil1.kategoriMobil());

        mobil1.create();
        mobil1.read();
        mobil1.update();
        mobil1.delete();

        System.out.println();

        // Object constructor 2
        Mobil mobil2 = new Mobil(
                "Honda",
                "Merah"
        );

        System.out.println("=== MOBIL 2 ===");
        mobil2.tampilData();
        System.out.println(mobil2.kategoriMobil());

        mobil2.create();
        mobil2.read();
        mobil2.update();
        mobil2.delete();

        System.out.println();

        // Object constructor 3
        Mobil mobil3 = new Mobil(
                "BMW",
                "Putih",
                2024,
                900000000,
                "KH 9999 ZZ"
        );

        System.out.println("=== MOBIL 3 ===");
        mobil3.tampilData();
        System.out.println(mobil3.kategoriMobil());

        mobil3.create();
        mobil3.read();
        mobil3.update();
        mobil3.delete();

        System.out.println();

        // Object class turunan
        MobilSport sport = new MobilSport(
                "Ferrari",
                "Kuning",
                2025,
                5000000000.0,
                "B 1 F1",
                350,
                "Twin Turbo"
        );

        System.out.println("=== MOBIL SPORT ===");

        sport.tampilData();

        System.out.println(
                sport.kategoriMobil()
        );

        sport.infoKecepatan();

        System.out.println(
                sport.statusTurbo()
        );

        sport.create();
        sport.read();
        sport.update();
        sport.delete();
    }
}