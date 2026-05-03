import java.util.Locale;
import java.util.Scanner;

public class listaVip {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in); 
        Locale.setDefault(Locale.US); 

        System.out.println("######### WELCOME ###########");  

        System.out.print("Digite quantos nomes devem acessar a lista: ");
        int n = sc.nextInt();
        sc.nextLine(); // buffer 

        String [] vet = new String[n]; 

        for(int i = 0; i < n; i++){
            System.out.print("Digite os nomes VIPS com acesso a festa: ");
            vet[i] = sc.nextLine();
            // não há buffer pois usamos String. 
           }   

           for(int i = 0; i < n; i++){
            System.out.println("Acesso liberado para: " + vet[i]);

           }

        
    }
} 


