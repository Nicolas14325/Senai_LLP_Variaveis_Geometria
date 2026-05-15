import java.util.Scanner;
public class calculcaixa {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe a medida da aresta da caixa: ");
        int a = ler.nextInt();
        int b = 6 * (a*a);
        System.out.printf("Área da caixa: %d \n", b);
    }
}