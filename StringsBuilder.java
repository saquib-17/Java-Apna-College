public class StringsBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Saffu");
        //set char / replace a character
        sb.setCharAt(3,'u' );
        System.out.println(sb);

        //insert a char
        sb.insert(5, 'h');
        System.out.println(sb);

        //delete a char
        sb.delete(3, 4);
        System.out.println(sb);

        //append a char(' ') or string(" ") 
        sb.append("haya");
        System.out.println(sb);

        //Length of a string
        System.out.println(sb.length());

        // //to reverse a String there are several solutions
        // for(int i=sb.length()-1; i>=0; i--){
        //     System.out.print(sb.charAt(i));
        // }

        // //reverse using String builder inbuilt function
        // String sb2 = String.valueOf(sb.reverse());
        // System.out.println(sb2);

        sb.reverse();
        System.out.println(sb);
    }
}
