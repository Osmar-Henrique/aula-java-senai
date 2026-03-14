import java.util.Scanner;

public class exercicioscanaula002 {
    public static void main(String[] args) {

        Scanner input;
        input = new Scanner(System.in);

        System.out.println("Insira a altura do usuário 1");
        double altura1 = input.nextDouble();

        System.out.println("Insira a altura do usuário 2");
        double altura2 = input.nextDouble();

        double difAltura = altura1 - altura2;
        System.out.println("A difença de altura será de " + difAltura + "m");

    }
}
