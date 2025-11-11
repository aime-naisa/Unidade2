import java.util.Scanner;

public class exer18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Digite o comprimento da parede (em metros):");
        double comprimento = sc.nextDouble();
       
        System.out.println("Digite a altura da parede (em metros):");
        double altura = sc.nextDouble();

        double area = comprimento * altura;
        double azulejosNecessarios = area * 9;
        double custo = azulejosNecessarios * 12.50;

        System.out.printf("Valor gasto com azulejos: R$ %.2f%n", custo);
      
        sc.close();        
    }
}
