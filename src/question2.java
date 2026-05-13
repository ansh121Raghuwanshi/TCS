
/*

🧮 Question 2
Given an integer array Arr of size N, the task is to find the count of elements whose value is greater than all of its prior elements.

Note:
The first element of the array should be considered in the count of the result.
For example, if Arr[] = {7, 4, 8, 2, 9},

7 is the first element → counted.

8 is greater than all previous elements → counted.

9 is also greater than all previous elements → counted.

Hence, total elements = 3.

Example 1
Input:

Code
5  → size of Arr
7  → Arr[0]
4  → Arr[1]
8  → Arr[2]
2  → Arr[3]
9  → Arr[4]
Output:

Code
3



*/
import java.util.*;
public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }
        int max= arr[0];
        int count=1;
        for(int i=1; i<n; i++){
            if (max < arr[i]){
                count++;
                max=arr[i];

            }
        }
        System.out.println(count);
        sc.close();
    }

}
