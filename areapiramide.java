import java.util.Scanner;
public class areapiramide{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double areatotal, areabase, arealado;
        System.out.println("Informe a area da base da piramide: ");
        areabase = ler.nextDouble();
        System.out.println("Informe a area lateral da piramide: ");
        arealado = ler.nextDouble();
        areatotal = areabase + arealado;
        System.out.printf("Area total da piramide: %.2f",areatotal);
    }
}