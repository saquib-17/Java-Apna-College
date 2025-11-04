import java.util.Scanner;

public class even {
    public static void main(String args[]) {
        // int n;
        // System.out.println("Enter number to print even numbers");
        // Scanner sc=new Scanner(System.in);
        // n=sc.nextInt();
        // for(int i=0;i<=n;){
        //     System.out.print(i+"\t");
        //     i=i+2;
        // }


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :  ");
        int n = sc.nextInt();
        if(n%2 ==0){
            System.out.println("even value");
        }else{
            System.out.println("Not even value");
        }
        














        sc.close();
    }
}
