import java.util.Scanner;

public class exer03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Insira o raio: ");
        double raio = sc.nextDouble();

        double pi = 3.14159;
        double area = pi * raio * raio;
        
        System.out.printf("%.4f%n", area);
        
        sc.close();
    }
}
