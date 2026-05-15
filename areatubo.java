import java.util.Scanner;
public class areatubo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double altura, areatotal, pi;
        int raio;
        pi = 3.14;
        System.out.println("Informe a altura do tubo: ");
        altura = ler.nextDouble();
        System.out.println("Informe o raio do tubo: ");
        raio = ler.nextInt();
        areatotal = (2 * pi * raio *(raio + altura));
        System.out.printf("Area total do tubo: %.2f ",areatotal);
    }
}