import java.util.Scanner;

public class exer06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Infomre seu numero de funcionario: ");
        int numeroFuncionario = sc.nextInt();

        System.out.println("Infomre seu numero de horas trabalhadas: ");
        int horas = sc.nextInt();

        System.out.println("O valor recebido a hora: ");
        double valorHora = sc.nextDouble();
        
        double salario = horas * valorHora;
       
        System.out.printf("NUMBER = %d%n", numeroFuncionario);
        System.out.printf("SALARY = U$ %.2f%n", salario);
       
        sc.close();
    }
}
