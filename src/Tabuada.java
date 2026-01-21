import java.util.Scanner;

public class Tabuada {

    public static void main(String[] args){
        System.out.println("Bem vindo!\nTabuada eletronica:");
        menuIterativo();

    }

    //Função responsavel por calular a tabuada
    public static void calculadoraDeTabuada(int numero){
        for (int i = 1; i <= 10; i++) {
            System.out.println("|" + numero + " x " + i + " = " + numero*i + "|");
        }

    }

    public static void menuIterativo() {
        Scanner sc = new Scanner(System.in);

        int opcaoMenu;
        do {
            System.out.println("Digite um numero: ");
            int numeroInserido = sc.nextInt();
            calculadoraDeTabuada(numeroInserido);

            opcaoMenu = lerOpcaoMenu(sc);
            if (opcaoMenu == 2){
                break;
            }

            System.out.println("Digite uma palavra ou uma frase: ");
            sc.nextLine(); //Limpar buffer
            String texto = sc.nextLine();
            System.out.println("Você digitou: " + texto);

            opcaoMenu = lerOpcaoMenu(sc);

        } while(opcaoMenu == 1);

        System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
        sc.close();
    }

    //Funçao que verificar se o usuario escolheu uma opçao valida dentro do menu
    public static int lerOpcaoMenu(Scanner sc){
        int opcao;
        do {
            System.out.println("Opcão 1: Continuar");
            System.out.println("Opção 2: Sair.");
            opcao = sc.nextInt();

            if (opcao != 1 && opcao != 2){
                System.out.println("Numero digitado e invalido digite novamente: ");
            }

        } while (opcao != 1 && opcao != 2);
        return opcao;
    }
}
