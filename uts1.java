import java.util.Scanner;

public class uts1 {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        
        double tarifPerproyek,biayaInternet;

        System.out.print("Masukkan biaya tarif : ");
        tarifPerproyek = ns.nextDouble();
      
        System.out.print("Masukkan biaya internet : ");
        biayaInternet = ns.nextDouble();

        double totalPendapatanKotor = (tarifPerproyek + biayaInternet);
        System.out.println("Total pendapatan kotor freelancer adalah : " + totalPendapatanKotor);

        // terdapat potongan biaya platform
        double potonganTotalPendapatanKotor = totalPendapatanKotor * 0.12;
        System.out.println("Biaya platform : " + potonganTotalPendapatanKotor);

        // total pendapatan kotor setelah di potong
        double pendapatanPotongan = totalPendapatanKotor - potonganTotalPendapatanKotor;
        System.out.println("Total pendapatan setelah terdapat potongan : " + pendapatanPotongan);

        // biaya operasional
        double biayaOpersional,bonus;
        System.out.println("Biaya operasional : ");
        biayaOpersional = ns.nextDouble();
        System.out.println("Biaya bonus : ");
        bonus = ns.nextDouble();

        // total pendapatan kotor setelah ada biaya operasional
        double totalAkhir = (pendapatanPotongan-biayaOpersional) + bonus;
        System.out.println("Pendapatan bersih bulanan adalah : " + totalAkhir);

        ns.close();
    }
}
