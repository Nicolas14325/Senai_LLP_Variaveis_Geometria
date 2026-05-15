import java.util.Scanner;
public class calculretangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Insira a base do retângulo: ");
        int a = ler.nextInt();
        System.out.println("Insira a altura do retângulo: ");
        int b = ler.nextInt();
        int c = a*b;
        System.out.printf("Área do retângulo: %d ", c);
    }
    }