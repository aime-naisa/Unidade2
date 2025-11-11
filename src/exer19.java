import java.util.Scanner;

public class exer19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite o valor de B:");
        double B = sc.nextDouble();
       
        System.out.println("Digite o valor de C:");
        double C = sc.nextDouble();
        
        System.out.println("Digite o valor de D:");
        double D = sc.nextDouble();

        double A = B; 
        double valorC = D; 

        System.out.println("Valor de A: " + A);
        System.out.println("Valor de C: " + valorC);

        sc.close();
    }
}
