public class recursion {
    public static int first = -1;
    public static int last  = -1 ;
    public static void findOccurance(int idx , String str, char element){
        if(idx == str.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }
        int curentChar = str.charAt(idx);
        if(curentChar == element){
            if(first == -1){
                first = idx;
            }
            else{
                last = idx;
            }
        }
        findOccurance(idx+1, str, 'h');
    }
    public static void main(String[] args) {
        String str = "bcaadaehshdhhfoihfaahfoindcshoaofaah";
        findOccurance(0, str, 'h' );
        
    }
}

