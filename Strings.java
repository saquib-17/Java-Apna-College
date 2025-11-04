import java.util.*;
public class Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String firstName = "Mohammed";
        // String lastName = "Saquib Ansari";
        // //concatenation
        // String fullName =firstName +"@"+lastName;
        // System.out.println(firstName);
        // System.out.println(lastName);
        // System.out.println(fullName);

        //length function
        // System.out.println(firstName.length());
        // System.out.println(lastName.length());
        // System.out.println(fullName.length());

        //charAt function which splits every word from a string by using indices values
        //but we have to give a loop 0 to length
        // for(int i=0;i<fullName.length();i++){
        //     System.out.print(fullName.charAt(i)+" ");
        // }

    //    String name = lastName.substring(0,3);
    //    System.out.println(name);

        // int num = 123;
        // String str =Integer.toString(num);
        // System.out.println(str);

        // String str ="123";
        // int num =Integer.parseInt(str);
        // System.out.println(num);

        // System.out.println("Enter how many names you want to enter: ");
        // int n=sc.nextInt();
        // String  array[] = new String[n];
        // int tolLength = 0;
        // System.out.println("Enter names : ");
        // for(int i=0; i<n; i++){
        //     array[i]=sc.next();
        //     tolLength += array[i].length();
        // }
        // System.out.println("The length of all String name is : "+tolLength);
        // sc.close(); 

        // //Replace e with i in a given string
        // System.out.println("Enter your name: ");
        // String name = sc.nextLine();
        // String result ="";
        // for(int i=0;i<name.length(); i++){
        //     if(name.charAt(i) == 'e'|| name.charAt(i) == 'E'){
        //         result =result + 'i' ;
        //     }else{
        //         result += name.charAt(i);
        //     }
        // }
        // System.out.println(result);


        // //email print 
        // System.out.println("Enter your Email id");
        // String email = sc.nextLine();
        // String username = "";
        // for(int i=0; i<email.length(); i++){
        //     if(email.charAt(i) == '@'){
        //         break;
        //     }else{
        //         username += email.charAt(i);
        //     }
        // }
        // System.out.println(username);

        StringBuilder name = new StringBuilder("Saquib");
        name.setCharAt(0, 'T');
        System.out.println(name);
        name.insert(0, 'M');
        System.out.println(name);      
        name.delete(0, 2);
        System.out.println(name);  
        name.append('S');
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.reverse());

        sc.close();
    }
}
