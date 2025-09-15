/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package paket_makanan;
import java.util.Scanner;

/**
 *
 * @author nndosssv
 */
public class Paket_Makanan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== MENU PAKET MAKANAN ===");
        System.out.println("1. Paket A (Nasi + Ayam Goreng + Teh) - Rp 25.000");
        System.out.println("2. Paket B (Nasi + Ikan Bakar + Es Jeruk) - Rp 30.000");
        System.out.println("3. Paket C (Nasi + Sate Ayam + Air Mineral) - Rp 28.000");
        System.out.println("4. Paket D (Nasi + Soto Ayam + Teh Manis) - Rp 27.000");
        System.out.println("=============================");
        System.out.print("Pilih paket (1-4): ");
        int pilihan = input.nextInt();
        
        String namaPaket = "";
        int harga = 0;
        
        if (pilihan == 1) {
            namaPaket = "Paket A (Nasi + Ayam Goreng + Teh)";
            harga = 25000;
        } else if (pilihan == 2) {
            namaPaket = "Paket B (Nasi + Ikan Bakar + Es Jeruk)";
            harga = 30000;
        } else if (pilihan == 3) {
            namaPaket = "Paket C (Nasi + Sate Ayam + Air Mineral)";
            harga = 28000;
        } else if (pilihan == 4) {
            namaPaket = "Paket D (Nasi + Soto Ayam + Teh Manis)";
            harga = 27000;
        } else {
            System.out.println("Pilihan tidak tersedia!");
            return; 
        }
        
         System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Paket yang dipilih : " + namaPaket);
        System.out.println("Harga              : Rp " + harga);
        System.out.println("Terima kasih telah memesan!");
    }
    
}
