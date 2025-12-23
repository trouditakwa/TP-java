package tpjava1;

import java.util.Scanner;

public class ex8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du triangle : ");
        int n = sc.nextInt();

        System.out.print("Entrez le symbole : ");
        String symbole = sc.next();

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(symbole);
            }
            System.out.println();
        }

        sc.close();
    }
}
