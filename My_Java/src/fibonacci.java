import java.util.Scanner;

public class fibonacci {
    public static void main(String[] arr) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int n = sc.nextInt();
        int a = 0, b = 1;
        System.out.println("fibonacci");
        for (int i = 0; i < n; i++) {
            System.out.println(a + " ");
            int next = a + b;
            a = b;
            b = next;

        }
    }
}

