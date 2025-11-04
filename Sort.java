public class Sort {
//function to print sorted arrays
public static void printArray(int arr[]) {
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
}
    public static void main(String[] args) {
    
    
        //BUBBLE SORT TECHNICQUE
        //TIME COMPEXCITY IS o(n^2)
        //     int arr[] = {9,6,8,4,7,2,5};

    //     //bubble sort
    //     for(int i=0; i<arr.length-1; i++){
    //         //for sorted print
    //         for(int j=0; j<arr.length-i-1; j++){
    //             //to check greater number
    //             if(arr[j] > arr[j+1]){
    //                 //swapping
    //                 int temp = arr[j];
    //                 arr[j] = arr[j+1];
    //                 arr[j+1] = temp;
    //             }
    //         }
    //     }
    //     printArray(arr);
    // }



    // //SELECTION SORT
    // //TIME COMPLEXCITY IS o(n^2)
    // int arr[] = {9,6,2,8,3,7};
    // //selection sort
    // for(int i=0; i<arr.length-1; i++){
    //     //i value assign to smallest variable
    //     int smallest = i;
    //     //to check which number is smallest in the array from the smallest indice
    //     for(int j=i+1; j<arr.length; j++){
    //         //to check the smallest number
    //         if(arr[smallest] > arr[j]){
    //             smallest = j;
    //         }
    //     }
    //     int temp = arr[smallest];
    //     arr[smallest] = arr[i];
    //     arr[i] = temp;
    // }
    // printArray(arr);



    //insertion sort
    int arr[] = {9,3,2,6,8,7};
    for(int i=1; i<arr.length; i++){
        int current = arr[i];
        int j = i-1;
        while(j>=0 && current < arr[j]){
            arr[j+1] = arr[j];
            j--;
        }
        //placement
        arr[j+1] = current;
    }
    printArray(arr);
}
}