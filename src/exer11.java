import java.util.Scanner;

public class exer11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite o valor A:");
        double A = sc.nextDouble();
        
        System.out.println("Digite o valor B:");
        double B = sc.nextDouble();
        
        System.out.println("Digite o valor C:");
        double C = sc.nextDouble();

        double pi = 3.14159;
        double triangulo = (A * C) / 2;
        double circulo = pi * C * C;
        double trapezio = ((A + B) * C) / 2;
        double quadrado = B * B;
        double retangulo = A * B;

        System.out.printf("Triângulo: %.3f%n", triangulo);
        System.out.printf("Círculo: %.3f%n", circulo);
        System.out.printf("Trapézio: %.3f%n", trapezio);
        System.out.printf("Quadrado: %.3f%n", quadrado);
        System.out.printf("Retângulo: %.3f%n", retangulo);

        sc.close();        
    }
}
