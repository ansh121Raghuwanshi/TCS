
   /*
    🧩 Problem Statement –
    Given a string S (input consisting of * and #).
    The length of the string is variable.
    The task is to find the minimum number of * or # to make it a valid string.

    A string is considered valid if the number of * and # are equal.
    The * and # can be at any position in the string.

            🧠 Note:
    The output will be a positive or negative integer based on the number of * and # in the input string.

    If * > # → positive integer

    If # > * → negative integer

    If # = * → 0

            💡 Example:
    Input: ####***
    Output: 0 → number of * and # are equal */

   import java.util.Scanner;

   public class question{
       public static void main(String[] args) {


      Scanner sc = new Scanner(System.in);
      String s= sc.nextLine();
      int countStar=0 , countHash=0;
      for (char ch : s.toCharArray()) {
          if (ch == '*') countStar++;
          else if (ch == '#') countHash++;
      }
          System.out.println(countStar - countHash);
          sc.close();

       }
   }





