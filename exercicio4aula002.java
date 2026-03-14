import java.util.Scanner;

public class exercicio4aula002 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Insira o seu primeiro nome ");
        String nome = input.next();
        System.out.println("Insira o seu sobrenome ");
        String sobrenome = input.next();

        String nomeCompleto = nome +" " + sobrenome;
        System.out.println("Seu nome é : " + nomeCompleto);



    }
}
