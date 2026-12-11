import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int[] ar = new int[n];

        for(int i = 0; i < n; i++) {
            ar[i] = scanner.nextInt();
        }

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                if(ar[i] > ar[j]){
                    int temp = ar[i];
                    ar[i] = ar[j];
                    ar[j] = temp;
                }
            }
        }

        for(int i = 0; i < n; i++){
            System.out.print(ar[i] + " ");
        }
    }
}