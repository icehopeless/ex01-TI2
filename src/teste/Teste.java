package teste;
import java.util.*;

class Teste {
public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int numero1,numero2,soma;

        System.out.print("Digite o primeiro numero: ");
        numero1 = scanner.nextInt();

        System.out.print("Digite o segundo numero: ");
        numero2 = scanner.nextInt();

        soma = numero1 + numero2;

        System.out.println("Soma: " + soma);

        scanner.close();
    }
}
