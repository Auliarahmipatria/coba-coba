import java.util.Scanner;

class Main {

    public static double f(double x) {
        return (Math.pow(x, 3) + 4 * Math.pow(x, 2) - 10);
    }

    public static double g(double x) {
        return Math.sqrt((10 - Math.pow(x, 3)) / 4);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double x0, x1, toleransi;
        int iterasiMax, iterasi = 1;

        System.out.print("Masukkan tebakan awal x0: ");
        String s = input.next();
        s = s.replace(",", "."); // agar bisa input 1,5 atau 1.5
        x0 = Double.parseDouble(s);

        System.out.print("Masukkan toleransi kesalahan: ");
        toleransi = input.nextDouble();

        System.out.print("Masukkan jumlah iterasi maksimum: ");
        iterasiMax = input.nextInt();

        System.out.println("\nIterasi\t\tx\t\tf(x)\t\t|x1 - x0|");
        System.out.println("--------------------------------------------------");

        do {
            x1 = g(x0);
            double error = Math.abs(x1 - x0);

            System.out.printf("%d\t\t%.6f\t%.6f\t%.6f\n", iterasi, x1, f(x1), error);

            if (error < toleransi) {
                System.out.println("\nAkar hampiran ditemukan!");
                System.out.printf("x ≈ %.6f\n", x1);
                System.out.println("hidup ini");
                break;
            }

            x0 = x1;
            iterasi++;
        } while (iterasi <= iterasiMax);

        if (iterasi > iterasiMax) {
            System.out.println("\nIterasi maksimum tercapai, solusi belum konvergen.");
        }

        input.close();
    }
}
