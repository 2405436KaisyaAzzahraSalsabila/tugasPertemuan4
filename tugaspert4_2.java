import java.util.Scanner;

public class tugaspert4_2 {
    public static void main (String[] args){
        Scanner scanner = new Scanner (System.in); 
        
        System.out.print("Masukkan nilai a (batas awal) : ");
        int a = scanner.nextInt();

        System.out.print("Masukkan nilai b (batas akhir) : ");;
        int b = scanner.nextInt();
        System.out.println(" ");

        System.out.println("Bilangan genap : ");
        for (int i = a; i <= b; i++){
            if (i % 2 != 0){
                continue; // melanjutkan ke iterasi berikutnya jika i adalah bilangan ganjil
            }
            System.out.printf("%d ", i);
        }
    }    
}