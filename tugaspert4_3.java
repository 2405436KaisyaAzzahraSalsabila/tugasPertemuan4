import java.util.Scanner;

public class tugaspert4_3 {
    public static void main (String[] ags){
        Scanner scanner = new Scanner (System.in);

        System.out.print("Masukkan angka a : ");
        int a = scanner.nextInt();

        System.out.print("Masukkan angka b : ");
        int b = scanner.nextInt();

        System.out.println("\n--- Menghitung GCD dari " + a + " dan " + b + " ---");

        // Bagian 1: Menampilkan semua faktor persekutuan
        System.out.println("Faktor-faktor persekutuan yang ditemukan:");
        for (int i = 1; i <= Math.min(a, b); i++){
            if (a % i == 0 && b % i == 0){
                System.out.println("Angka " + i + " adalah faktor persekutuan.");
            }
        }

        // Bagian 2: Algoritma Euclidean untuk menghitung GCD
        int x = a;
        int y = b;
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
         
        int gcd = Math.abs(x);
        System.out.println("\nHasil Akhir (GCD/FPB) = " + gcd);
        
        scanner.close(); // Praktik yang baik: menutup scanner
    }
}