import java.util.Scanner;

public class operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int a =0;
        a = ++n;
        System.out.println(n);
        System.out.println(a);
        sc.close();

    }
}
