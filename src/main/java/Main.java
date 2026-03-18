
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados

        Scanner sc = new Scanner(System.in);

        int  A, B, SOMA;
        
        A = Integer.parseInt(sc.nextLine());
        B = Integer.parseInt(sc.nextLine());

        SOMA = A + B;

        System.out.printf("SOMA = " + SOMA);
        
    }
}