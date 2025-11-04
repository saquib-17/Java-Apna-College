import java.util.Scanner;
public class functions{
  // public static void calculate(int a,int b,int c){
  //   int average = (a+b+c)/3;
  //   System.out.println("The Average of three numbers is :   " +average);
  //   return ;
  // }
  // public static void main(String[] args) {
  //   Scanner sc = new Scanner(System.in);
  //   System.out.println("Enter 3 numbers to print to average");
  //   int a=sc.nextInt();
  //   int b=sc.nextInt();
  //   int c=sc.nextInt();
  //   calculate(a, b, c);
  //   sc.close(); 
  // }

  // public static void calculate(int n){
  //   int sum=0;
  //   for(int i=1;i<=n;i+=2){
  //    sum = sum+i;
  //   }
  //   System.out.println(sum);
  // }
  // public static void main(String[] args) {
  //   Scanner sc=new Scanner(System.in);
  //   int n=sc.nextInt();
  //   calculate(n);
  //   sc.close();
  // }

  // public static void calculate(int a,int b){
  //   if(a>b){
  //     System.out.println(a+" is Greater");
  //   }else{
  //     System.out.println(b+" is Greater");
  //   }
  // }
  // public static void main(String[] args) {
  //   Scanner sc = new Scanner(System.in);
  //   System.out.println("Enter 2 numbers");
  //   int a=sc.nextInt();
  //   int b=sc.nextInt();
  //   calculate(a, b);
  //   sc.close();
  // }

  // public static void calculate(double r){
  //   double circum = 2 * 3.142 * r;
  //   System.out.println("circumference of a cirlce is: " +circum);
  // }
  // public static void main(String[] args) {
  //   Scanner sc = new Scanner(System.in);
  //   System.out.println("Enter Radius value");
  //   int r=sc.nextInt();
  //   calculate(r);
  //   sc.close();

  // }

  public static void calculate(int age){
    if(age >= 18){
      System.out.println(age+ "  is Eligible for vote");
    }else{
      System.out.println(age+ " is not a Eligible for vote");
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your age");
    int age=sc.nextInt();
    calculate(age);
    sc.close();
  }
}