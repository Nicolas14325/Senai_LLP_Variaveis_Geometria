import java.util.Scanner;
public class areabola {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double areadabola, raio, pi;
        pi = 3.14;
        System.out.println("Informe o raio da bola: ");
        raio = ler.nextDouble();
        areadabola = 4 * pi * (raio * raio);
        System.out.printf("Area total da bola: %.2f ",areadabola);
    }
}