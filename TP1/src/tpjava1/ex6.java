package tpjava1;

import java.util.Scanner;

public class ex6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nombres = new int[6];

        System.out.println("Entrez 6 entiers :");
        for (int i = 0; i < 6; i++) {
            nombres[i] = sc.nextInt();
        }

        int max = nombres[0];
        for (int i = 1; i < 6; i++) {
            if (nombres[i] > max) {
                max = nombres[i];
            }
        }

        System.out.println("Le maximum est = " + max);
        sc.close();
    }
}
