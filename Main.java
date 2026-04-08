
import java.util.*;

public class Main {
    // Ini adalah method main (pintu masuk program)
    public static void main(String[] args) {
        // Karena kita menggunakan static, kita bisa memanggilnya seperti ini:
        // System.out.println("jundan & " + sayHelloFromNewClass()); 
        jalankanProgramInput();
    }

    // Method ini harus berada DI DALAM kurung kurawal class Main
    public static String sayHelloFromNewClass() {
        String nama = "yudyud";
        Integer umur = 18;
        return nama + " berumur " + umur + " tahun.";
    }
    
    public static void jalankanProgramInput() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama kamu: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur kamu: ");
        int umur = input.nextInt();
        
        System.out.print("Masukkan tinggi badan (contoh: 170,5): ");
        double tinggi = input.nextDouble();

        // Menampilkan hasil dengan memanggil method lain atau langsung
        System.out.println("\n--- Data Berhasil Disimpan ---");
        System.out.println("Nama   : " + nama);
        System.out.println("Umur   : " + umur + " tahun");
        System.out.println("Tinggi : " + tinggi + " cm");

        input.close();
    }
} // Penutup class Main





