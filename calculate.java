import java.util.Scanner;
class calculate{
    public static void main(String[] args){
        int a,b;
        System.out.println("Enter a and b values");
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("which operation you need to perform");
        System.out.println("1.addition");
        System.out.println("2.subtraction");
        System.out.println("3.multiplication");
        System.out.println("4.division");
        System.out.println("5.modulas");
        System.out.println("enter your choice");
        int choice=sc.nextInt();
        if(choice==1){
            System.out.println(a+b);
        }else if (choice==2) {
            System.out.println(a-b);
        }else if (choice==3) {
            System.out.println(a*b);
        }else if (choice==4) {
            System.out.println(a/b);
        }else if (choice==5) {
            System.out.println(a%b);
        }
      sc.close();
}
}

