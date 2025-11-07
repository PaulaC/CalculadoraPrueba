import java.util.Scanner;
public class Calculadora {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double num1, num2, num3, resultado;
            char operador;

            System.out.println("=== Calculadora Sencilla ===");
            System.out.print("Introduce el primer número: ");
            num1 = sc.nextDouble();

            System.out.print("Introduce el operador (+, -, *, /): ");
            operador = sc.next().charAt(0);

            System.out.print("Introduce el segundo número: ");
            num2 = sc.nextDouble();

            //Para la segunda versión del proyecto añadimos otro número
            System.out.print("Introduce el tercer número: ");
            num3 = sc.nextDouble();

            switch (operador) {
                case '+':
                    resultado = num1 + num2;
                    break;
                case '-':
                    resultado = num1 - num2;
                    break;
                case '*':
                    resultado = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        System.out.println("Error: no se puede dividir entre cero.");
                        return;
                    }
                    resultado = num1 / num2;
                    break;
                default:
                    System.out.println("Operador no válido.");
                    return;
            }

            System.out.println("Resultado: " + resultado);
            sc.close();
        }
}


