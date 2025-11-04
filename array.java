import java.util.Scanner;
class array {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the size of a array: ");
        // int size=sc.nextInt();
        // int num[] = new int[size];
        // //input from user 
        // System.out.println("Enter "+size+" values: ");
        // for(int i=0;i<size;i++){
        //     num[i] = sc.nextInt();
           
        // }
        // //search element
        // System.out.println("Enter search element: ");
        // int x=sc.nextInt();
        // //Output to display
        // for(int i=0;i<num.length;i++){
        //     if(num[i]==x){
        //         System.out.println("x found at index : "+i);
        //     }
        // }
        // System.out.println("The length of an array is : "+num.length);

        // System.out.println("Enter how many names you want to print: ");
        // int size = sc.nextInt();
        // String name[]=new String[size];
        // //user input 
        // System.out.println("Enter names: ");
        // for(int i=0;i<size;i++){
        //     name[i]=sc.next();
        // }
        // //output 
        // System.out.println("The names are");
        // for(int i=0;i<size;i++){
        //     System.out.print(name[i]+" ");
        // }

        // System.out.println("Enter how many numbers: ");
        // int n=sc.nextInt();
        // int num[] = new int[n];

        // //User input
        // System.out.println("Enter "+n+" numbers : ");
        // for(int i=0;i<n;i++){
        //     num[i]=sc.nextInt();
        // }
        
        // int min = Integer.MAX_VALUE;
        // int max = Integer.MIN_VALUE;

        // for(int i=0;i<n;i++){
        //     if(num[i]<min){
        //         min = num[i];
        //     }
        //     else if(num[i]>max){
        //         max = num[i];
        //     }
        // }
        
        // System.out.println("The Greatest number in an array is : "+max);
        // System.out.println("The Lowest number in an array is : "+min);

        System.out.println("Enter how many numbers: ");
        int n = sc.nextInt();
        int num[] = new int[n];

        //user input 
        System.out.println("Enter "+n+" numbers: ");
        for(int i=0;i<n;i++){
            num[i] = sc.nextInt();
        }
        boolean isAscending = true;

        //to check the order
        for(int i=0;i<num.length-1;i++){
            // num.length-1 is a condition for descending order
            if(num[i]>num[i+1]){
                isAscending = false;
            }
        }
        if(isAscending){
            System.out.println("The array is in Ascending order: ");
        }else{
            System.out.println("The array is not in Ascending order: ");
            
        }
        
        
        
        
        
        sc.close();
    }
}
