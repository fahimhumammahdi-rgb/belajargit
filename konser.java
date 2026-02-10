import java.util.Scanner ;

public class konser {
    public static void main (String []args){
        Scanner in = new Scanner (System.in);
        
        int n =in.nextInt();
        String nama []=new String [n];
        int umur []=new int [n];
        String tiket []=new String [n];
        
        for (int i=0;i<n;i++){
            nama [i]=in.next();
            umur [i]=in.nextInt();
            tiket [i]=in.next();
        }
        
         System.out.println("=== Hasil Pemrosesan Penonton Konser Coldiac ===");
         System.out.println("  ");
        for (int i=0;i<n;i++){
            System.out.println("Penonton "+(i+1)+": "+nama[i]);
            System.out.println("umur: "+umur[i]);
            System.out.println("Tiket: "+tiket[i]);
            if (umur [i]<17){
                System.out.println("Area: Seating");
            }
            else System.out.println("Area: Seating");
            
            if ((i+1)%5==0||tiket[i].equals("VIP")||tiket[i].equals("vip")){
                System.out.println("Marchandise: YA");
            }
            else System.out.println("Marchandise: TIDAK");
            System.out.println(" ");
        }
        
    }
}