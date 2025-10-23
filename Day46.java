import java.util.Scanner;

public class Day46 {
    public static void main(String[] args) {
        
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan pesanan:");
        int menu =n.nextInt();
        
        switch (menu){
            case 1:
                System.out.println("nasi goreng - Rp 12.000");
                break;
            case 2:
                System.out.println("mie ayam -  Rp 15.000");
                break;
            case 3:
                System.out.println("nasi kuning - Rp 8.000");
                break;
            case 4:
                System.out.println("ayam goreng - Rp 15.000");
                break;
            default:
                System.out.println("menu tidak tersedia");
                break;
            
        }
    }
    
}
