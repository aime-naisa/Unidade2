import java.util.Scanner;

public class exer01 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o valor A: ");
        int a = sc.nextInt();

        System.out.println("Insira o valor B: ");
        int b = sc.nextInt();
        
        System.out.println(a + b);

        sc.close();
    }
}
