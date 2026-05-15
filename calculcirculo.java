import java.util.Scanner;
public class calculcirculo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe o raio do círculo: ");
        int a = ler.nextInt();
        double pi;
        pi = 3.14;
        double c = (a*a) * pi;
        System.out.printf("Área do círculo: %.2f \n", c);
    }
}