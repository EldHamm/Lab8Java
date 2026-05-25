package timus;

import java.util.Locale;
import java.util.Scanner;

public class Task1020 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        double r = in.nextDouble();

        double[] x = new double[n];
        double[] y = new double[n];

        for (int i = 0; i < n; i++) {
            x[i] = in.nextDouble();
            y[i] = in.nextDouble();
        }

        double length = 0;

        for (int i = 0; i < n; i++) {
            int next = (i + 1) % n;

            double dx = x[i] - x[next];
            double dy = y[i] - y[next];

            length += Math.sqrt(dx * dx + dy * dy);
        }

        length += 2 * Math.PI * r;

        System.out.printf("%.2f%n", length);

        in.close();
    }
}