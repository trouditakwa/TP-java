package tpjava1;

import java.util.Scanner;

public class ex4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la chaîne : ");
        String chaine = sc.nextLine();

        System.out.print("Combien de fois ? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println(chaine);
        }

        sc.close();
    }
}

	
