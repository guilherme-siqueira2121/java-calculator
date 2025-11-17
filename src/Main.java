import java.util.Scanner;
import java.text.DecimalFormat;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.##");
        boolean repeat = true;

        System.out.println("Bem-vindo(a) à Calculadora!");

        while (repeat) {
            System.out.println("Insira dois números para efetuar uma operação numérica.");

            int number1 = selectNumber(sc, "Primeiro valor: ");
            int number2 = selectNumber(sc, "Segundo valor: ");
            int oper = selectOper(sc);

            try {
                double result = separateOperations(oper, number1, number2, sc);
                System.out.println("Resultado: " + df.format(result));
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Deseja calcular novamente? (s/n ou sair): ");
            String answer = sc.nextLine().trim().toLowerCase();

            while (!answer.equals("s") && !answer.equals("n") && !answer.equals("sair")) {
                System.out.println("Entrada inválida. Por favor, insira um valor válido: ");
                answer = sc.nextLine().trim().toLowerCase();
            }

            if (answer.equals("n") || answer.equals("sair")) {
                repeat = false;
                System.out.println("Obrigado por utilizar a Calculadora. Até logo!");
            }
        }

        sc.close();
    }

    private static int selectNumber(Scanner sc, String message) {
        int number = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(message);
            String input = sc.nextLine();

            try {
                number = Integer.parseInt(input);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, selecione uma entrada válida.");
            }
        }

        return number;
    }

    private static int selectOper(Scanner sc) {
        int oper = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Insira 1 para soma. 2 para subtração. 3 para multiplicação. 4 para divisão. ");
            String input = sc.nextLine();

            try {
                oper = Integer.parseInt(input);

                if (oper >= 1 && oper <= 4) {
                    valid = true;
                } else {
                    System.out.println("Opção inválida. Escolha entre 1 e 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Insira entre 1 e 4.");
            }
        }

        return oper;
    }

    private static double separateOperations(int oper, int number1, int number2, Scanner sc) {
        switch (oper) {
            case 1:
                System.out.println("Você selecionou soma.");
                return sum(number1, number2);
            case 2:
                System.out.println("Você selecionou subtração.");
                return subtract(number1, number2);
            case 3:
                System.out.println("Você selecionou multiplicação.");
                return multiply(number1, number2);
            case 4:
                System.out.println("Você selecionou divisão.");
                return divide(number1, number2);
            default:
                throw new IllegalArgumentException("Entrada inválida: " + oper);
        }
    }

    private static double sum(int number1, int number2) {
        return number1 + number2;
    }

    private static double subtract(int number1, int number2) {
        return number1 - number2;
    }

    private static double multiply(int number1, int number2) {
        return number1 * number2;
    }

    private static double divide(int number1, int number2) {
        if (number2 == 0) {
            throw new ArithmeticException("Não é possível dividir por 0!");
        }
        return (double) number1 / number2;
    }
}