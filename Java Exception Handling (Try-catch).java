import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            // Membaca input sebagai integer
            int x = sc.nextInt();
            int y = sc.nextInt();
            
            // Melakukan pembagian
            System.out.println(x / y);
            
        } catch (InputMismatchException e) {
            // Menangani jika input bukan integer 32-bit atau mengandung karakter lain
            System.out.println("java.util.InputMismatchException");
        } catch (ArithmeticException e) {
            // Menangani pembagian dengan nol
            System.out.println(e);
        } catch (Exception e) {
            // Menangani pengecualian umum lainnya jika diperlukan
            System.out.println(e);
        } finally {
            sc.close();
        }
    }
}
