import java.util.*;

public class MainJalan {
    public static void main( String []args){
        Scanner in = new Scanner (System.in);

        int n = in.nextInt();
        int start []= new int [n];
        int end []= new int [n];

        for (int i=0;i<n;i++){
            start [i]=in.nextInt();
            end[i]=in.nextInt();
        }
        for (int i=0;i<n;i++){
            if (start[i]>=end[i]){
                System.out.println("Tidak ada perbaikan jalan");
                break;
            }
            if (i!=(n-1)){
                if (end [i]>=start[i+1]){
                    end [i]=end [i+1];
                    for (int j=(i+1);j<n;j++){
                        start[j]=start [j+1];
                        end [j]=end [j+1];
                    }
                    n-=1;
                }

            }
        }

        for (int i=0;i<n;i++){
            System.out.println(start[i]+" "+ end[i]);
        }

        //prabowo antek aseng

    }
}
