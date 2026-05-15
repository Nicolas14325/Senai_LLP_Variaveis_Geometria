import java.util.Scanner;
public class calcultriangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe a base do triângulo: ");
        int a = ler.nextInt();
        System.out.println("Informe a altura do triângulo: ");
        int b = ler.nextInt();
        double c = (a*b)/2;
        System.out.printf("Área do triângulo: %.2f \n",c);
    }
}