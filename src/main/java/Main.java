import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados
        //beecrownd 1004

        Scanner sc = new Scanner(System.in);

        int  A, B, PROD;
        
        A = Integer.parseInt(sc.nextLine());
        B = Integer.parseInt(sc.nextLine());

        PROD = A * B;

        System.out.println("PROD = " + PROD);
        
        //selecionar arquivo - refatorar nome do arquivo.java para Main - move-lo para fora Source Packages - abrir propriedades do projeto - Run - selecionar Main
    }
}
