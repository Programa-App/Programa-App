import java.util.Scanner;

public class temperatura {

    static void temperatura(double temperatura) {


        if (temperatura <= 30) {

            System.out.println("Aceitável");

        } else {

            System.out.println("Alerta de temperatura");

        }

    }

    static void Umidade(double Umidade) {

        if (Umidade <= 25) {

            System.out.println("Aceitável");

        } else {

            System.out.println("Alerta de umidade");

        }
    }

    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double temperatura, umidade;

        System.out.println("Qual a temperatura?");
        temperatura = scan.nextDouble();

        temperatura(temperatura);

        System.out.println("Qual a umidade?");
        umidade = scan.nextDouble();

        Umidade(umidade);


        scan.close();

    }
}
