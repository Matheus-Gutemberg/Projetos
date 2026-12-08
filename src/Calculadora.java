import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        double primeiro = Double.parseDouble(scanner.nextLine());
        System.out.println("Digite o segundo número:");
        double segundo = Double.parseDouble(scanner.nextLine());
        System.out.println("Digite a operação:");
        String op = scanner.nextLine();
        double resultado = 0;

        switch (op) {
            case "+":
                resultado = primeiro + segundo;
                break;
            case "-": 
                resultado = primeiro - segundo;
                break;
            case "*":
                resultado = primeiro * segundo; 
                break;
            case "/":
                resultado = primeiro / segundo;
                break;
        }
        System.out.println("Resultado: " + resultado);
    }
}
