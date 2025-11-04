import java.util.Scanner;

public class driven {
    public static void main(String[] args) {
        int choice;
        System.out.println("Enter a number , 1 for continue and 0 for stop");
        Scanner sc=new Scanner(System.in);
        choice=sc.nextInt();
        while (choice == 1) {
            System.out.println("Enter your marks");
            int marks=sc.nextInt();
            //out of 100
            if(marks >= 90){
                System.out.println("Distinction Student");
            }else if(marks<=89 & marks>=60){
                System.out.println("First Class Student");
            }else if(marks>=35 & marks<=59){
                System.out.println("Second Class Student");
            }else if(marks<34){
                System.out.println("Failed Student");
            }
            break;
        }
        sc.close();
    }
}
