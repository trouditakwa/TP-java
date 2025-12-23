package tpjava1;

import java.util.Scanner;

public class ex9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la base X : ");
        int x = sc.nextInt();

        System.out.print("Entrez l'exposant n : ");
        int n = sc.nextInt();

        int resultat = 1;
        for (int i = 0; i < n; i++) {
            resultat *= x;
        }
        System.out.println(x + " puissance " + n + " = " + resultat);

        sc.close();
    }
}
