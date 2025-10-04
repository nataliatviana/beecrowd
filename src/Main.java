import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int soma = 0;

        int inicio = Math.min(X,Y);
        int fim = Math.max(X,Y);

        for(int i = inicio + 1; i < fim; i++){
            if(i%2 != 0){
                soma += i;

            }
        }
        System.out.println(soma);
        sc.close();

    }
}
