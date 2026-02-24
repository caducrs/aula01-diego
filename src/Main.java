//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {

    public static void main(String [] args ) {

        System.out.println("Digite o nome:");
        Scanner sc= new Scanner(System.in);
        String Nome = sc.nextLine();

        System.out.println("Digite o ano Atual:");
        int AnoAtual = sc.nextInt();

        System.out.println("Digite o Ano do Nascimento:");
        int AnoNasce = sc.nextInt();

        int Idade = AnoAtual - AnoNasce ;


        System.out.println("Sua idade é " + Idade);

    }

}