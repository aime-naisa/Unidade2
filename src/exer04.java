import java.util.Scanner;

public class exer04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Insira o valor A: ");
        double A = sc.nextDouble();

        System.out.println("Insira o valor B: ");
        double B = sc.nextDouble();
        
        double media = (A * 3.5 + B * 7.5) / 11;
       
        System.out.printf("MEDIA = %.5f%n", media);
       
        sc.close();
    }
}
