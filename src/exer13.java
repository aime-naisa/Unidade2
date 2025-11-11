import java.util.Scanner;

public class exer13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Digite a distância em km:");
        int distancia = sc.nextInt();

        int tempoMinutos = distancia * 2;

        System.out.println("Tempo para o carro Y alcançar a distância: " + tempoMinutos + " minutos");
       
        sc.close();        
    }
}
