import java.util.Scanner;

public class exer05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o valor A: ");
        int A = sc.nextInt();

        System.out.println("Insira o valor B: ");
        int B = sc.nextInt();

        System.out.println("Insira o valor C: ");
        int C = sc.nextInt();

        System.out.println("Insira o valor D: ");
        int D = sc.nextInt();

        int diferenca = (A * B) - (C * D);

        System.out.println("DIFERENCA = " + diferenca);
       
        sc.close();
    }
}
