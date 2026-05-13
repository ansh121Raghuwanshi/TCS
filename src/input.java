import java.util.*;
public class input {

    //  CASE 1- ARRAY SIZE IS GIVEN

//    public static void main(String[] args){
//        Scanner sc= new Scanner(System.in);
//        int n = sc.nextInt(); // kitne element inseet krne h
//        int[] arr = new int[n]; // new array banaya
//        for(int i=0; i<n; i++){
//            arr[i]=sc.nextInt(); // usme values dali
//        }
//        for(int a: arr){
//            System.out.print(a+" "); // values print karwai
//        }
//    }

    // DYNAMIC ARRAY

//public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    int n = sc.nextInt();
//    ArrayList<Integer> arr = new ArrayList<>(); // for dynamic array
//    for (int i = 0; i < n ; i++) {
//        arr.add(sc.nextInt());
//    }
//    for(int a: arr){
//        System.out.print(a+" ");
//    }
//    sc.close();
//
//    CASE 2- ARRAY SIZE IS NOT GIVEN ---- COMMA SEPERATED , SPACE SEPERATED

//    SPACE SEPERATED
//public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    String input = sc.nextLine(); // string input liya
//    // "1,2,3,4,5"
//    String [] ch = input.split(" "); // string array me covert karenge
//    // "1" "2" "3"
//    ArrayList<Integer> arr= new ArrayList<>();
//    for(String token :ch ){
//        // token = "1"
//        int num = Integer.parseInt(token);
//        arr.add(num);
//    }
//    for(int a:arr){
//        System.out.print(a+" ");
//    }
//
//}
//    FOR COMMA SEPERATED
//public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    String input = sc.nextLine(); // string input liya
//    // "1,2,3,4,5"
//    String [] ch = input.split(","); // string array me covert karenge
//    // "1" "2" "3"
//    ArrayList<Integer> arr= new ArrayList<>();
//    for(String token :ch ){
//        // token = "1"
//        int num = Integer.parseInt(token);
//        arr.add(num);
//    }
//    for(int a:arr){
//        System.out.print(a+" ");
//    }
//
//}
//   IN CASE [1,2,3,4,5],(),{} koi bhi bracket ho - AASA DIYA HO TO COMMA WALA TO SIKH GAYE BAS {} BRACES KE LIYE CHECK LAGA DO
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String input = sc.nextLine();
//        if (input.startsWith("[") && input.endsWith("]")){
//            input= input.substring(1,input.length()-1);
//        }
//        String [] ch = input.split(",");
//        ArrayList<Integer> arr= new ArrayList<>();
//        for(String token :ch ){
//            int num = Integer.parseInt(token);
//            arr.add(num);
//        }
//        for(int a:arr){
//            System.out.print(a+" ");
//        }
//
//    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // 1 print krne ke baad program end kyuki 1 ke baad ki puri space ko empty consider kr liya iske liye sc.nextLine() krna padega
       sc.nextLine();
        String s =sc.nextLine(); // yadi phele string h to koi dikkat nhi but phele int h to dikkat h
    System.out.println(n + "" + s);

sc.close();
}
}
