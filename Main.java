import java.util.Scanner;
public class Main {

    static int singleNumber(int[] arr) {
        int result = 0;

        
        for (int i = 0; i < 32; i++) {
            int count = 0;

            
            for (int j = 0; j < arr.length; j++) {
                if (((arr[j] >> i) & 1) == 1) {
                    count++;
                }
            }

           
            if (count % 3 != 0) {
                result = result | (1 << i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Single Number = " + singleNumber(arr));

        sc.close();
    }
}