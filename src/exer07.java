import java.util.Scanner;

public class exer07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("informe seu nome: ");
        String nome = sc.nextLine();

        System.out.println("informe seu salario: ");
        double salarioFixo = sc.nextDouble();

        System.out.println("informe o total de suas vendas: ");
        double totalVendas = sc.nextDouble();
        
        double totalReceber = salarioFixo + (totalVendas * 0.15);
       
        System.out.printf("TOTAL = R$ %.2f%n", totalReceber);
       
        sc.close();
    }
}
