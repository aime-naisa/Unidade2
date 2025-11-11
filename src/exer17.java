import java.util.Scanner;

public class exer17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Digite o nome do funcionário:");
        String nome = sc.nextLine();
        
        System.out.println("Digite o número de horas trabalhadas:");
        int horas = sc.nextInt();
       
        System.out.println("Digite o número de dependentes:");
        int dependentes = sc.nextInt();

        double salarioTrabalho = horas * 10.0;
        double salarioFamilia = dependentes * 60.0;
        double descontos = salarioTrabalho * (0.085 + 0.05);
        double salarioBruto = salarioTrabalho + salarioFamilia;
        double salarioLiquido = salarioBruto - descontos;

        System.out.println("Nome: " + nome);
        System.out.printf("Salário bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Salário líquido: R$ %.2f%n", salarioLiquido);

        sc.close();        
    }
}
