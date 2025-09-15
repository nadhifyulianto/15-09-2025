import java.util.Scanner;

public class TebakAngka {
    public static void main(String[] args) {
         int tebakAngka = 55;
        int angkaRahasia = 22;
        int i = 0;
        Scanner input = new Scanner (System.in);

        System.out.println("=====PERMAINAN TEBAK ANGKA RAHASIA=====");
        System.out.println("Tebak angka dari 1-66");
        System.out.println("=======================================");
       
        do{
        System.out.println("tebakan anda");
        tebakAngka =input.nextInt();

        if (tebakAngka > angkaRahasia) {
            System.out.println("tebakan anda terlalu tinggi");
        System.out.println("============================");
        } else if (tebakAngka < angkaRahasia) {
            System.out.println("tebakan anda terlalu rendah");
        System.out.println("============================");
        }else {
            System.out.println("Jawaban anda benar");
            
        }

         
        
    }while (tebakAngka != angkaRahasia);
    input.close();
}
}
