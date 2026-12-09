
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] copy = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            copy[i] = arr[i];
        }

        System.out.println("Copied Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(copy[i] + " ");
        }
    }
}
// Time Complexity: O(n)
// Space Complexity: O(n) auxiliary space
