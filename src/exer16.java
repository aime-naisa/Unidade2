import java.util.Scanner;

public class exer16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Digite a quantidade de latas de 350 ml:");
        int latas350 = sc.nextInt();
       
        System.out.println("Digite a quantidade de garrafas de 600 ml:");
        int garrafas600 = sc.nextInt();
       
        System.out.println("Digite a quantidade de garrafas de 2 litros:");
        int garrafas2l = sc.nextInt();

        double litros = (latas350 * 350 + garrafas600 * 600 + garrafas2l * 2000) / 1000.0;

        System.out.printf("Total de litros: %.3f L%n", litros);
       
        sc.close();        
    }
}
