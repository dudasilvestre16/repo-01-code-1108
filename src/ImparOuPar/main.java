package ImparOuPar;

import java.util.Scanner;
 
public class main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome do primeiro jogador: ");
        String jogador1 = entrada.nextLine();

        System.out.print(jogador1 + ", escolha ímpar ou par: ");
        String escolha1 = entrada.nextLine().toLowerCase();

        System.out.print("Nome do segundo jogador: ");
        String jogador2 = entrada.nextLine();

        System.out.print(jogador2 + ", escolha ímpar ou par: ");
        String escolha2 = entrada.nextLine().toLowerCase();

        if (escolha1.equals(escolha2)) {
            System.out.println("Os dois jogadores escolheram a mesma opção. Jogo encerrado.");
            return;
        }

        System.out.print(jogador1 + ", digite um número: ");
        int n1 = entrada.nextInt();

        System.out.print(jogador2 + ", digite um número: ");
        int n2 = entrada.nextInt();

        int soma = n1 + n2;

        System.out.println("Soma: " + soma);

        String resultado;

        if (soma % 2 == 0) {
            resultado = "par";
        } else {
            resultado = "ímpar";
        }

        System.out.println("Resultado: " + resultado);

        if (resultado.equals(escolha1)) {
            System.out.println("Vencedor: " + jogador1);
        } else {
            System.out.println("Vencedor: " + jogador2);
        }

        entrada.close();
    }
}