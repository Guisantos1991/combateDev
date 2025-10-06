package application;

import java.sql.SQLOutput;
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
        champion.setName(scanner.nextLine());
        System.out.print("Vida inicial: ");
        champion.setLife(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Ataque: ");
        champion.setAttack(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Armadura: ");
        champion.setArmor(scanner.nextInt());
        scanner.nextLine();
        Champion champion1 = new Champion(champion.getName(), champion.getLife(),
                champion.getAttack(), champion.getArmor());

        System.out.println("Digite os dados do segundo campeão: ");
        System.out.print("Nome: ");
        champion.setName(scanner.nextLine());
        System.out.print("Vida inicial: ");
        champion.setLife(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Ataque: ");
        champion.setAttack(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Armadura: ");
        champion.setArmor(scanner.nextInt());
        scanner.nextLine();
        Champion champion2 = new Champion(champion.getName(), champion.getLife(),
                champion.getAttack(), champion.getArmor());


        System.out.print("\nQuantos turnos você deseja executar? ");
        int n = scanner.nextInt();
        scanner.nextLine();


        for (int i = 0; i < n; i++) {
            champion1.takeDamage(champion2);
            champion2.takeDamage(champion1);
            System.out.printf("Resultado do turno %s:\n", i + 1);
            System.out.println(champion1.status());
            System.out.println(champion2.status());

            if(champion1.getLife() == 0 || champion2.getLife() == 0){
                break;
            }
        }
            System.out.println("\nFIM DE COMBATE");


            scanner.close();

    }}
