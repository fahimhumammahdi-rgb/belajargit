import java.util.Scanner;

public class PengukuranSuhu {
    public static void main (String[]args){
        Scanner in =new Scanner(System.in);
        
        int n = in.nextInt();
        
        for (int i=0;i<n;i++){
            int m =in.nextInt();
            int suhu[] =new int [m];
            
            for(int j=0;j<m;j++){
                suhu [j]=in.nextInt();
            }
            
            int max =suhu [0];
            int min =suhu [0];
            int sum=0;
            
            for (int j=0;j<m;j++){
                if (max<suhu [j])
                max=suhu [j];
                if (min>suhu[j])
                min= suhu [j];
                sum +=suhu[j];
            }
            
            int rata =sum/m;
            
            System.out.println("Hari ke-"+(i+1)+":");
            System.out.println("Tertinggi: "+max);
            System.out.println("Terendah: "+ min);
            System.out.println("Rata-rata: "+rata);
            
        }
        
        
    }
}