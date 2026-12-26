import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("Calculadora");
            System.out.println("Escolha o tipo de operação ou aperte 5 para sair: ");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.println("Opção selecionada: soma");
                    System.out.println("Digite o primeiro valor: ");
                    double numero = scanner.nextDouble();
                    System.out.println("Digite o segundo valor: ");
                    double numero2 = scanner.nextDouble();
                    double resultado = numero + numero2;
                    System.out.printf("%.2f + %.2f = %.2f\n", numero, numero2, resultado);
                }
                case 2 -> {
                    System.out.println("Opção selecionada: subtração");
                    System.out.println("Digite o primeiro valor: ");
                    double numero = scanner.nextDouble();
                    System.out.println("Digite o segundo valor: ");
                    double numero2 = scanner.nextDouble();
                    double resultado = numero - numero2;
                    System.out.printf("%.2f - %.2f = %.2f\n", numero, numero2, resultado);
                }
                case 3 -> {
                    System.out.println("Opção selecionada: multiplicação");
                    System.out.println("Digite o primeiro valor: ");
                    double numero = scanner.nextDouble();
                    System.out.println("Digite o segundo valor: ");
                    double numero2 = scanner.nextDouble();
                    double resultado = numero * numero2;
                    System.out.printf("%.2f x %.2f = %.2f\n", numero, numero2, resultado);
                }
                case 4 -> {
                    System.out.println("Opção selecionada: divisão");
                    System.out.println("Digite o primeiro valor: ");
                    double numero = scanner.nextDouble();
                    System.out.println("Digite o segundo valor: ");
                    double numero2 = scanner.nextDouble();
                    if (numero2 == 0) {
                        System.out.println("Não é possivel dividir por zero!");
                    } else {
                        double resultado = numero / numero2;
                        System.out.printf("%.2f / %.2f = %.2f\n", numero, numero2, resultado);
                    }
                }
                case 5 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}

