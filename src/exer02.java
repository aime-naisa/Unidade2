import java.util.Scanner;

public class exer02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insiria o valor A: ");
        int a = sc.nextInt();

        System.out.println("Insiria o valor B: ");        
        int b = sc.nextInt();

        
        System.out.println(a * b);
        sc.close();
    }
}
