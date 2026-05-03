import java.util.Locale;
import java.util.Scanner;
public class entradas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner call = new Scanner(System.in);

        String nomeUm, nomeDois;
        double salarioUm, salarioDois; 
        int idade;
        char sexo;

        nomeUm = call.nextLine();
        salarioUm = call.nextDouble();
        call.nextLine(); //buffer

        nomeDois = call.nextLine();
        salarioDois = call.nextDouble();
        call.nextLine();// buffer

        idade = call.nextInt();
        call.nextLine(); // buffer 
        sexo = call.nextLine().charAt(0);

        System.out.printf("O primeiro usuário é chamado de: %s e recebe todo mês R$ %.2f ", nomeUm, salarioUm);
        System.out.println();
        System.out.printf("O segundo usuário é chamado de: %s e recebe todo mês R$ %.2f ", nomeDois , salarioDois);
        System.out.println();
        System.out.println("A idade média dos usuários é de: " + idade + " anos");
        System.out.println("Digite o seu sexo (M/F): " + sexo);

        call.close();


        
    }
}