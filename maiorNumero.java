import java.util.Scanner;

public class maiorNumero {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        for (int i = 1; i <= 5; i++) {
            int numero = 0;
            while (true) {
                System.out.println("Digite o " + i + "° número");
                if (scan.hasNextInt()) {
                    numero = scan.nextInt();
                    break;
                } else {
                    System.out.println("Erro: Por favor, digite um número inteiro válido.");
                    scan.next();

                    if (numero > maior) {
                        maior = numero;
                    }
                }
            }
        }
        System.out.println("Maior número digitado: " + maior);
    }
}
