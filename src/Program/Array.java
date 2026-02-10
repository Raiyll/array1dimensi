package Program;
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        int[] NILAI = new int[10];
        int i;

        Scanner sc = new Scanner(System.in);

        try {
            for (i = 0; i < 5; i++) {
                System.out.print("masukkan nilai[" + i + "]=");
                NILAI[i] = sc.nextInt();
            }
            for (i = 0; i < 5; i++) {
                System.out.println("nilai[" + i + "]=" + NILAI[i]);
            }
        }
        catch (Exception e) {
            System.out.println("Salah");
        }
    }
}
