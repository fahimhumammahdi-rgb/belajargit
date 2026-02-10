import java.util.Scanner;

public class tokomain {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);

        System.out.println("mw beli berapa buah ?");
        int n = in.nextInt();
        int pilih []=new int[n];
        buah daftar []=new buah[n];
        buah nanas=new buah("nanas",15000);
        buah apel=new buah("apel",10000);
        buah semangka=new buah("semangka",12000);
        buah leci=new buah("leci",20000);
        buah mangga=new buah("mangga",10000);

        for (int i=0;i<n;i++){
            System.out.println(nanas.getnama());
            System.out.println(apel.getnama());
            System.out.println(semangka.getnama());
            System.out.println(leci.getnama());
            System.out.println(mangga.getnama());
            pilih[i]=in.nextInt();
            if (pilih[i]==1){
                daftar [i]=nanas;
            }
            else if (pilih[i]==2){
                daftar [i]=apel;
            }
            else if (pilih[i]==3){
                daftar [i]=semangka;
            }
            else if (pilih[i]==4){
                daftar [i]=leci;
            }
            else if (pilih[i]==5){
                daftar [i]=mangga;
            }
        }

        int total =0;
        for  (int i=0;i<n;i++){
            total+= daftar[i].getharga();
        }
        System.out.println("Total harga buah : "+total);

        System.out.println("Daftar belanjaan :");
        for  (int i=0;i<n;i++){
            System.out.println(daftar[i].getnama());
        }
    }
}
