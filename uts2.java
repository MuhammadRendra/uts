import java.util.Scanner;

public class uts2 {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("PENDAPATAN BERSIH 1 BULAN");

        double tarifPerproyek, biayaInternet;

        System.out.print("Masukkan biaya tarif : ");
        tarifPerproyek = ns.nextDouble();

        System.out.print("Masukkan biaya internet : ");
        biayaInternet = ns.nextDouble();

        double totalPendapatanKotor = (tarifPerproyek + biayaInternet);
        System.out.println("Total pendapatan kotor freelancer adalah : " + totalPendapatanKotor);

        // terdapat potongan biaya platform
        double potonganBiayaPlatform = totalPendapatanKotor * 0.12;
        System.out.println("Biaya platform : " + potonganBiayaPlatform);

        // total pendapatan kotor setelah di potong
        double pendapatanPotongan = totalPendapatanKotor - potonganBiayaPlatform;
        System.out.println("Total pendapatan setelah terdapat potongan : " + pendapatanPotongan);

        // biaya operasional
        double biayaOpersional, bonus;
        System.out.print("Biaya operasional : ");
        biayaOpersional = ns.nextDouble();
        System.out.print("Biaya bonus : ");
        bonus = ns.nextDouble();

        // total pendapatan kotor setelah ada biaya operasional
        double totalAkhir = (pendapatanPotongan - biayaOpersional) + bonus;
        System.out.println("Pendapatan bersih bulanan adalah : " + totalAkhir);

        while (true) {

            System.out.println("MENU UTAMA");
            System.out.println("1. Periksa Keuntungan Pendapatan Bersih Per Bulan");
            System.out.println("2. Periksa keuntungan Pendapatan Bersih Per Tahun");
            System.out.println("3. Tampilan Total Potongan Platform Sehatun");
            System.out.println("4. Keluar Program");
            System.out.println("Pilih  MENU");

            int pilihan = ns.nextInt();
            ns.nextLine();

            switch (pilihan) {
                case 1:
                    // biaya langganan aplikasi desain dalam sebulan
                    int biayaLanggananAplikasi = 40000;

                    if (totalAkhir < biayaLanggananAplikasi && totalAkhir < biayaInternet) {
                        System.out.println("Anda rugi dalam jasa desain grafis");

                    } else if (totalAkhir == 0 && totalAkhir < biayaLanggananAplikasi && totalAkhir == biayaInternet) {
                        System.out.println("Anda belum memasukkan biaya yang diinginkan");
                    } else {
                        System.out.println("Anda mendapatkan keuntungan");
                    }

                    break;

                case 2:
                    // biaya langganan aplikasi desain dalam setahun "T ==> Tahun"
                    int biayaLanggananAplikasiT = 40000 * 12;

                    // biaya langganan aplikasi desain dalam setahun "T ==> Tahun"
                    biayaInternet = biayaInternet * 12;

                    // pendapatan bersih pertahun
                    double pendapatanBPT = 12 * totalAkhir;
                    if (totalAkhir == 0) {
                        System.out.println("Data belum tersedia");
                    } else {
                        if (pendapatanBPT < biayaLanggananAplikasiT && pendapatanBPT < biayaInternet) {
                            System.out.println("Dalam setahun Anda rugi dalam jasa desain grafis");
                        } else {
                            System.out.println("Dalam setahun Anda mendapatkan keuntungan");
                        }
                    }

                    break;

                case 3:
                    // total potongan platform setahun (PPS ==> Potongan Platform Setahun)
                    double totalPPS = potonganBiayaPlatform * 12;
                    if (totalAkhir == 0) {
                        System.out.println("Data belum dapat dihitung");
                    } else {
                        System.out.println("Total potongan platform setahun adalah : " + totalPPS);
                    }
                    break;

                case 4:
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid");
                    break;

            }
            String status;
            System.out.println("Apakah ingin mengulang ? Ya/Tidak");
            status = ns.nextLine();

            if (status.equals("Ya")) {
                System.out.println("Masukkan pilihan lagi");
            } else {
                break;
            }

        }
        ns.close();
    }
}
