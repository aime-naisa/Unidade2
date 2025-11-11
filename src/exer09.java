import java.util.Scanner;

public class exer09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite o valor em dólares:");
        double dolares = sc.nextDouble();
        
        System.out.println("Digite a cotação do dólar:");
        double cotacao = sc.nextDouble();
        
        double reais = dolares * cotacao;
       
        System.out.printf("Valor em reais: R$ %.2f%n", reais);
       
        sc.close();        
    }
}
