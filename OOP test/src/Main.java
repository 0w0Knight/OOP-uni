import java.util.Arrays;
import java.util.Scanner;



public class Main {

    public static void bubbleSort(int[] arr, int size){
        for(int i = 0; i < size; i++) {
            for (int j = i; j < size; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int[] ar = new int[n];

        for(int i = 0; i < n; i++) {
            ar[i] = scanner.nextInt();
        }

        bubbleSort(ar, n);
        
        for(int i = 0; i < n; i++){
            System.out.print(ar[i] + " ");
        }
    }
}