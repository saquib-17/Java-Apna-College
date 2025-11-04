import java.util.*;
 class twoarry {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter how many rows and columns : ");
        // int rows = sc.nextInt();
        // int cols = sc.nextInt();
        // int num[][] = new int[rows][cols];

        // //user input
        // //for Rows
        // System.out.println("Enter numbers: ");
        // for(int i=0; i<rows; i++){
        //     for(int j=0; j<cols; j++){
        //         num[i][j] = sc.nextInt();
        //     }
        // }

        // //search
        // System.out.println("The Search element: "); 
        // int search = sc.nextInt();

        // //Output
        // for(int i=0; i<rows; i++){
        //     for(int j=0; j<cols; j++){
        //         if(num[i][j] == search){
        //             System.out.println("The element found at indices at: (" +i+","+j+")");
        //         }
        //     }
        // }

        System.out.println("Enter the how many rows and columns: ");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int matrix[][] = new int[n][m];
        System.out.println("Enter matrix elements : ");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        //Transpose of a matrix
        System.out.println("The Transpose of a matrix is : ");
        for(int j=0;j<m;j++){
            for(int i=0;i<n;i++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
