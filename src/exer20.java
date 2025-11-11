import java.util.Scanner;

public class exer20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Digite o número de dobras (sempre par):");
        int dobras = sc.nextInt();

        int quadrados = (int) Math.pow(2, dobras);

        System.out.println("Número de quadrados visíveis após desdobrar: " + quadrados);

        sc.close();        
    }
}
