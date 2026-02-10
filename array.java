import java.util.Scanner;

public class array {
    public static void main (String []args){
        Scanner in=new Scanner(System.in);

        String buah []= {"nanas","apel","semangka","leci","mangga"};

        int harga []={15000,10000,12000,20000,10000};

        System.out.println("mw beli berapa buah ?");
        int n=in.nextInt();
        int pilih[]=new int[n];
        for (int i=0;i<n;i++){
        System.out.println("1. "+buah[0]);
        System.out.println("2. "+buah[1]);
        System.out.println("3. "+buah[2]);
        System.out.println("4. "+buah[3]);
        System.out.println("5. "+buah[4]);
        System.out.println("pilih buah yang ingin di beli :");
        pilih[i]=in.nextInt();
        }

        int total=0;
        for (int i=0;i<n;i++){
            total +=harga[pilih[i]-1];
        }
        System.out.println("Total belanja anda ="+total);

        System.out.println("List belanja anda :");
        for (int i=0;i<n;i++){
            System.out.println(buah[pilih[i]-1]);
        }



    }
}
