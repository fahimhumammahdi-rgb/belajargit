import java.util.*;

public class solusijalan2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int start = -1;
        int end = -1;

        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            int b = in.nextInt();

            // Interval tidak valid
            if (a >= b) {
                System.out.println("Tidak ada perbaikan jalan");
                return;
            }

            // Interval pertama → langsung simpan
            if (i == 0) {
                start = a;
                end = b;
            } else {
                // Jika overlap → gabungkan
                if (a <= end) {
                    if (b > end) {   // versi manual tanpa Math.max
                        end = b;
                    }
                } else {
                    // Jika tidak overlap → cetak interval lama
                    System.out.println(start + "-" + end);
                    start = a;
                    end = b;
                }
            }
        }

        // Cetak interval terakhir
        System.out.println(start + "-" + end);
    }
}
