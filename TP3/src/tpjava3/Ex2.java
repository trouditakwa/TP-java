package tpjava3;

public class Ex2 {

    public static void main(String[] args) {

        int somme, x;
        somme = 0;
        x = 1;

        while (x <= 10) {
            somme = somme + x;
            x++;
        }

        System.out.println("La somme vaut : " + somme);

        int a = 5, b = 3, z;
        z = a++ + b;

        int compteur = 12;
        if (compteur > 10) {
            System.out.println("compteur est plus grand que 10");
        }

        int total = 20;
        int y = 5;
        total = total - --y;

        int q = 17, diviseur = 5;
        q = q % diviseur;
        q %= diviseur;
    }
}

