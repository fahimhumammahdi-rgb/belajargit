import java.util.Scanner;

public class main2 {
    public static void main (String[]args){
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        String []nama =new String [n];
        double []tugas =new double [n];
        double []uts =new double [n];
        double []uas =new double [n];
        double []hasil =new double [n];
        for (int i=0;i<n;i++){
            nama[i]=in.next();
            tugas [i] =in.nextInt();
            uts[i] =in.nextInt();
            uas[i]=in.nextInt();

            hasil[i] = hitungHasil(tugas[i],uts[i],uas[i]);
        }
        for (int i=0;i<n;i++){
            System.out.println ("Student "+(i+1));
            System.out.println(nama[i]+" - Final Score: "+hasil[i]);
            System.out.println( );
        }
    }

    static double hitungHasil(double a,double b,double c){
        return a*0.3+b*0.3+c*0.4;
    }
}
