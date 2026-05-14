/*
* Problem: Find the Odd Occurring Balloon Color
📝 Problem Statement

At a fun fair, a street vendor is selling balloons of different colours. You are given an array B of size N, where each element represents the colour of a balloon.

Your task is to find the colour that appears an odd number of times in the array.

📌 Rules
If more than one colour appears an odd number of times, return the first such colour (based on array order).
Balloon colours can be uppercase or lowercase characters.
If all colours appear an even number of times, print:
👉 "All are even"
📥 Input Format
First line: Integer N (number of balloons)
Next N lines: Each line contains a character representing balloon colour
📤 Output Format
Print the colour that appears odd number of times
OR print "All are even" if no such element exists
📊 Example
Input:
7
r
g
b
b
g
y
y
Output:
r
*
*
*
*
*
*
* */
import java.util.*;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] arr = new char[n];

        // input like: r g b b g y y
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next().charAt(0);
        }

        char result = fun(arr, n);

        if (result == ' ') {
            System.out.println("All are even");
        } else {
            System.out.println(result);
        }

        sc.close();
    }

    public static char fun(char[] arr, int n) {
        HashMap<Character, Integer> mp = new HashMap<>();
        char ans = ' ';

        for (int i = 0; i < n; i++) {
            mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < n; i++) {
            if (mp.get(arr[i]) % 2 != 0) {
                ans = arr[i];
                break;
            }
        }

        return ans;
    }
}