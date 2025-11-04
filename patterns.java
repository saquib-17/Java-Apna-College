public class patterns {
    public static void main(String[] args) {
        /*
         * Solid Rectangle
         * for(int i=1;i<=4;i++){
         * for(int j=1;j<=5;j++){
         * System.out.print("*");
         * }
         * System.out.println();
         * }
         */

        /* Hollow Rectangle */
        /*
         * int n=4 , m=5;
         * for(int i=1;i<=n;i++){
         * for(int j=1;j<=m;j++){
         * if(i==1 || j==1 || i==n || j==m){
         * System.out.print("*\t");
         * }else{
         * System.out.print(" " + "\t");
         * }
         * }
         * System.out.println();
         * }
         */

        // half Pyramid
        /*
         * for(int i=1;i<=4;i++){
         * for(int j=1;j<=i;j++){
         * System.out.print("*");
         * }
         * System.out.println();
         * }
         */

        // Inverted Half Pyramid
        /*
         * for(int i=1;i<=4;i++){
         * for(int j=4;j>=i;j--){
         * System.out.print("*");
         * }
         * System.out.println();
         * }
         */

        // 180d inverted Half Pyramid
        /*
         * int n=4;
         * for(int i=1;i<=n;i++){
         * //for space print
         * for(int j=1;j<=n-i;j++){
         * System.out.print(" ");
         * }
         * for(int j=1;j<=i;j++){
         * System.out.print("*");
         * }
         * System.out.println();
         * }
         */

        // Half pyramid with numbers
        /*
         * int n=5;
         * for(int i=1;i<=n;i++){
         * for(int j=1;j<=i;j++){
         * System.out.print(j + " ");
         * }
         * System.out.println();
         * }
         */

        // Inverted Half Pyramid with numbers
        // int n=5;
        // for(int i=n;i>=1;i--){
        // for(int j=1;j<=i;j++){
        // System.out.print(j);
        // }
        // System.out.println();
        // }

        // floyd's triangle
        /*
         * int num=1;
         * for(int i=1;i<=5;i++){
         * for(int j=1;j<=i;j++){
         * System.out.print(num +"\t");
         * num ++;
         * }
         * System.out.println();
         * }
         */

        // 0-1 triangle
        /*int n = 5, sum;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                sum = i + j;
                if (sum % 2 == 0) {
                    System.out.print("1\t");
                } else {
                    System.out.print("0\t");
                }
            }
            System.out.println();
        } */

        //Solid Rhombus
       /*for(int i=1;i<=5;i++){
        for(int j=4;j>=i;j--){
            System.out.print(" ");
        }
        for(int k=1;k<=i;k++){
            System.out.print("*");
        }
        for(int h=4;h>=i;h--){
            System.out.print("*");
        }
        System.out.println();
       } */

    //    //number pyramid
    //    int n=5;
    //   for(int i=1;i<=n;i++){
    //     //spacing 
    //     for(int j=1;j<=n-i;j++){
    //         System.out.print(" ");
    //     }
    //     //number print
    //     for(int k=1;k<=i;k++){
    //         System.out.print(i +" ");

    //     }
    //     System.out.println();
    //   } 

      //palindrome number pyramid
      /*int n=5;
     for(int i=1;i<=n;i++){
        //spacing
        for(int j=1;j<=n-i;j++){
            System.out.print(" \t");
        }
        //descending i to 1
        for(int j=i;j>=1;j--){
            System.out.print(j +"\t");
        }
        //ascending 2 to i
        for(int j=2;j<=i;j++){
            System.out.print(j +"\t");
        }
        System.out.println();
     } */
     
    //  //Butterfly pattern 
    //  //Upper Half  1 to n
    //  int n=4;
    //  for(int i=1;i<=n;i++){
    //     //first part
    //     for(int j=1;j<=i;j++){
    //         System.out.print("*");
    //     }
    //     //space print
    //     int space = 2*(n-i);
    //     for(int j=1;j<=space;j++){
    //         System.out.print(" ");
    //     }
    //     //second part
    //     for(int j=1;j<=i;j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    //  }
    //  //lower part n to 1 
    //  for(int i=n;i>=1;i--){
    //     //first part
    //     for(int j=1;j<=i;j++){
    //         System.out.print("*");
    //     }
    //     //space print
    //     int space = 2*(n-i);
    //     for(int j=1;j<=space;j++){
    //         System.out.print(" ");
    //     }
    //     //second part
    //     for(int j=1;j<=i;j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    //  }

    //(ANOTHER METHOD FOR SOLID RHOMBUS)........
    // int n=5;
    // for(int i=1;i<=n;i++){
    //     int sp = n-i;
    //     for(int j=1;j<=sp;j++){
    //         System.out.print(" ");
    //     }
    //     for(int j=1;j<=n;j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    // }

    //     //hollow solid rhombus
    //    int n=4 , m=5;
    //    for(int i=1;i<=n;i++){
    //     //space print
    //     int space = n-i;
    //     for(int j=1;j<=space;j++){
    //         System.out.print(" ");
    //     }
    //     //stars print
    //     for(int j=1;j<=m;j++){
    //         if(i==1 || j==1 || i==n || j==m){
    //             System.out.print("*");
    //         }else{
    //             System.out.print(" ");
    //         }
    //     }
    //     System.out.println();
    //    }


    //     //Diamond Print upper half
    //    int n=5;
    //    for(int i=1;i<=n;i++){
    //     //space
    //     for(int j=1;j<=n-i;j++){
    //         System.out.print(" ");
    //     }
    //     for(int k=1;k<=i;k++){
    //         System.out.print("*");
    //     }
    //     for(int h=2;h<=i;h++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    //    }
    //    for(int i=n;i>=1;i--){
    //     //space
    //     for(int j=1;j<=n-i;j++){
    //         System.out.print(" ");
    //     }
    //     for(int k=1;k<=i;k++){
    //         System.out.print("*");
    //     }
    //     for(int h=2;h<=i;h++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    //    }
     
        int n=4;
        for(int i=1;i<=n;i++){
            //space
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //Stars
            int star=2*i-1;
            for(int j=1;j<=star;j++){
                System.out.print("*");
            }
            System.out.println();
        }
         for(int i=n;i>=1;i--){
            //space
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //Stars
            int star=2*i-1;
            for(int j=1;j<=star;j++){
                System.out.print("*");
            }
            System.out.println();
        }
}
}
