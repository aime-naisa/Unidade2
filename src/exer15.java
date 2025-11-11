import java.util.Scanner;

public class exer15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Digite o valor monetário (ex: 576.73):");
        double valor = sc.nextDouble();

        int valorCentavos = (int) Math.round(valor * 100);

        System.out.println("NOTAS:");
        int notas100 = valorCentavos / 10000;
        valorCentavos %= 10000;
       
        int notas50 = valorCentavos / 5000;
        valorCentavos %= 5000;
        
        int notas20 = valorCentavos / 2000;
        valorCentavos %= 2000;
      
        int notas10 = valorCentavos / 1000;
        valorCentavos %= 1000;
       
        int notas5 = valorCentavos / 500;
        valorCentavos %= 500;
       
        int notas2 = valorCentavos / 200;
        valorCentavos %= 200;

        System.out.println(notas100 + " nota(s) de R$ 100.00");
        System.out.println(notas50 + " nota(s) de R$ 50.00");
        System.out.println(notas20 + " nota(s) de R$ 20.00");
        System.out.println(notas10 + " nota(s) de R$ 10.00");
        System.out.println(notas5 + " nota(s) de R$ 5.00");
        System.out.println(notas2 + " nota(s) de R$ 2.00");

        System.out.println("MOEDAS:");
        int moedas1 = valorCentavos / 100;
        valorCentavos %= 100;
        
        int moedas050 = valorCentavos / 50;
        valorCentavos %= 50;
       
        int moedas025 = valorCentavos / 25;
        valorCentavos %= 25;
       
        int moedas010 = valorCentavos / 10;
        valorCentavos %= 10;
      
        int moedas005 = valorCentavos / 5;
        valorCentavos %= 5;
       
        int moedas001 = valorCentavos;

        System.out.println(moedas1 + " moeda(s) de R$ 1.00");
        System.out.println(moedas050 + " moeda(s) de R$ 0.50");
        System.out.println(moedas025 + " moeda(s) de R$ 0.25");
        System.out.println(moedas010 + " moeda(s) de R$ 0.10");
        System.out.println(moedas005 + " moeda(s) de R$ 0.05");
        System.out.println(moedas001 + " moeda(s) de R$ 0.01");

        sc.close();        
    }
}
