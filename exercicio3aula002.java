import java.util.Scanner;

public class exercicio3aula002 {
    public static void main(String[] args) {

        Scanner input;
        input = new Scanner(System.in);
        System.out.println("Insira o valor da base ");
        double base = input.nextDouble();

        System.out.println("Insira o valor da altura");
        double altura = input.nextDouble();

        double area = base * altura;
        double perimetro = (base*2) + (altura*2);

        System.out.println("A àrea do retângulo será de " + area + "cm²");
        System.out.println("O perímetro do retangulo será de " + perimetro + "cm²");

    }
}
