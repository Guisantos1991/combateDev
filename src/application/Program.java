package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Champion;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Champion champion = new Champion();

        System.out.println("Digite os dados do primeiro campeão: ");
        System.out.print("Nome: ");
        champion.setName(scanner.next());
        System.out.print("Vida inicial: ");
        champion.setLife(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Ataque: ");
        champion.setAttack(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Armadura: ");
        champion.setArmor(scanner.nextInt());
        scanner.nextLine();




    scanner.close();
    }
}
