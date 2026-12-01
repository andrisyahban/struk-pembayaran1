package week7;

import java.util.Scanner;

public class uts2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi Konstanta dengan final double
        final double HARGA_KOPI_SUSU = 18000;
        final double HARGA_TEH_TARIK = 15000;
        final double HARGA_ROTI_BAKAR = 20000;
        final double HARGA_MIE_GORENG = 25000;
        final double HARGA_TOPPING = 10000;

        final double PERSEN_DISKON_MENU_2_4 = 0.10; // Diskon 10% khusus menu 2 & 4
        final double PERSEN_DISKON_BELANJA = 0.05;  // Diskon 5% jika subtotal >= 50.000
        final double PERSEN_BIAYA_LAYANAN = 0.10;   // Biaya layanan 10%

        // 1. Header & Input Identitas
        System.out.println("==========================================");
        System.out.println("              KAFE KOPI UISI              ");
        System.out.println("==========================================");
        System.out.print("Nama Pelanggan : ");
        String namaPelanggan = input.nextLine();
        System.out.print("No. Meja       : ");
        String noMeja = input.nextLine();

        // 2. Tampilkan Daftar Menu
        System.out.println("\n=== DAFTAR MENU ===");
        System.out.println("1. Kopi Susu   Rp" + (int) HARGA_KOPI_SUSU);
        System.out.println("2. Teh Tarik   Rp" + (int) HARGA_TEH_TARIK + " (Diskon 10%)");
        System.out.println("3. Roti Bakar  Rp" + (int) HARGA_ROTI_BAKAR);
        System.out.println("4. Mie Goreng  Rp" + (int) HARGA_MIE_GORENG + " (Diskon 10%)");

        // 3. Input Jumlah Porsi Semua Menu Sekaligus
        System.out.println("\n=== INPUT PESANAN (Isi 0 jika tidak pesan) ===");
        System.out.print("Jumlah Kopi Susu  : ");
        int qtyKopi = input.nextInt();
        System.out.print("Jumlah Teh Tarik  : ");
        int qtyTeh = input.nextInt();
        System.out.print("Jumlah Roti Bakar : ");
        int qtyRoti = input.nextInt();
        System.out.print("Jumlah Mie Goreng : ");
        int qtyMie = input.nextInt();

        // Perhitungan harga masing-masing menu & diskon khusus menu 2 & 4
        double totalKopi = qtyKopi * HARGA_KOPI_SUSU;
        
        double kotorTeh = qtyTeh * HARGA_TEH_TARIK;
        double diskonTeh = kotorTeh * PERSEN_DISKON_MENU_2_4;
        double totalTeh = kotorTeh - diskonTeh;

        double totalRoti = qtyRoti * HARGA_ROTI_BAKAR;

        double kotorMie = qtyMie * HARGA_MIE_GORENG;
        double diskonMie = kotorMie * PERSEN_DISKON_MENU_2_4;
        double totalMie = kotorMie - diskonMie;

        double subtotalMenu = totalKopi + totalTeh + totalRoti + totalMie;

        // 4. Pilihan Topping
        System.out.print("\nTambah Extra Shot Rp" + (int) HARGA_TOPPING + "? (y/n) : ");
        String pilihTopping = input.next();
        double biayaTopping = pilihTopping.equalsIgnoreCase("y") ? HARGA_TOPPING : 0;

        // 5. Pilihan Layanan
        System.out.println("\nPilih Layanan:");
        System.out.println("1. Dine In");
        System.out.println("2. Take Away");
        System.out.print("Pilihan (1/2) : ");
        int pilihLayanan = input.nextInt();
        String layanan = (pilihLayanan == 1) ? "Dine In" : "Take Away";

        // 6. Perhitungan Subtotal, Diskon Tambahan, Biaya Layanan, dan Total
        double subtotal = subtotalMenu + biayaTopping;
        double diskonBelanja = (subtotal >= 50000) ? (subtotal * PERSEN_DISKON_BELANJA) : 0;
        double biayaLayanan = subtotal * PERSEN_BIAYA_LAYANAN;
        double totalBayar = subtotal - diskonBelanja + biayaLayanan;

        // 7. Input Pembayaran
        System.out.println("\nTotal bayar : Rp" + (int) totalBayar);
        System.out.print("Uang bayar  : Rp");
        double uangBayar = input.nextDouble();
        double kembalian = uangBayar - totalBayar;

        // 8. Cetak Struk Akhir
        System.out.println("\n------------------------------------------");
        System.out.println("              STRUK PEMBELIAN             ");
        System.out.println("------------------------------------------");
        System.out.println("Nama Pelanggan : " + namaPelanggan);
        System.out.println("No. Meja       : " + noMeja);
        System.out.println("Layanan        : " + layanan);
        System.out.println("------------------------------------------");
        
        // Hanya mencetak menu yang dipesan (jumlah > 0)
        if (qtyKopi > 0) {
            System.out.println("Kopi Susu  : " + qtyKopi + " x Rp" + (int) HARGA_KOPI_SUSU + " = Rp" + (int) totalKopi);
        }
        if (qtyTeh > 0) {
            System.out.println("Teh Tarik  : " + qtyTeh + " x Rp" + (int) HARGA_TEH_TARIK + " = Rp" + (int) totalTeh + " (Disc 10%)");
        }
        if (qtyRoti > 0) {
            System.out.println("Roti Bakar : " + qtyRoti + " x Rp" + (int) HARGA_ROTI_BAKAR + " = Rp" + (int) totalRoti);
        }
        if (qtyMie > 0) {
            System.out.println("Mie Goreng : " + qtyMie + " x Rp" + (int) HARGA_MIE_GORENG + " = Rp" + (int) totalMie + " (Disc 10%)");
        }
        
        System.out.println("Biaya Topping            = Rp" + (int) biayaTopping);
        System.out.println("------------------------------------------");
        System.out.println("Subtotal                 = Rp" + (int) subtotal);
        System.out.println("Diskon Belanja (5%)      = Rp" + (int) diskonBelanja);
        System.out.println("Biaya Layanan (10%)      = Rp" + (int) biayaLayanan);
        System.out.println("TOTAL BAYAR              = Rp" + (int) totalBayar);
        System.out.println("Uang Bayar               = Rp" + (int) uangBayar);
        System.out.println("Kembalian                = Rp" + (int) kembalian);
        System.out.println("------------------------------------------");
        System.out.println("Terima kasih sudah berkunjung!");

        input.close();
    }
}