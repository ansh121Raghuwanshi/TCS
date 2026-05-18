

/*
* 🟡 Problem: Monkeys and Food Distribution
📝 Problem Statement

There are N monkeys sitting on the branches of a tree. Travelers offer them bananas (m) and peanuts (p).

Each monkey can eat:

k bananas OR
j peanuts

When a monkey comes down, it eats and does not return to the tree.

Only one monkey comes down at a time.

⚠️ Special Condition
If the remaining bananas are less than k OR peanuts are less than j,
then one monkey can eat all the leftover food (both bananas and peanuts together).
🎯 Task

Find the number of monkeys left on the tree after some monkeys come down and eat.

📥 Input Format
n → Total number of monkeys
m → Total bananas
p → Total peanuts
k → Bananas eaten by one monkey
j → Peanuts eaten by one monkey
📤 Output Format
Print the number of monkeys remaining on the tree
📊 Example 1
Input:
10 12 12 3 3
Output:
2
Explanation:
12/3 = 4 monkeys eat bananas
12/3 = 4 monkeys eat peanuts
Total = 8 monkeys
Remaining = 10 - 8 = 2
📊 Example 2 (Edge Case)
Input:
5 2 1 3 2
Output:
4
Explanation:
No monkey can fully eat bananas or peanuts
But leftovers exist → 1 monkey eats all
Remaining = 5 - 1 = 4
💡 Constraints (assumed typical)
1 ≤ n, m, p ≤ 10⁵
1 ≤ k, j ≤ 10⁵
🔥 Key Insight

👉 Use:

(m / k) + (p / j) + (if leftovers exist → +1)
*
*
*
* */








import java.util.*;
public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // monkeys
        int m = sc.nextInt(); // bananas
        int p = sc.nextInt(); // peanuts
        int k = sc.nextInt(); // bananas per monkey
        int j = sc.nextInt(); // peanuts per monkey

        int result = monkeysLeft(n, m, p, k, j);
        System.out.println(result);

        sc.close();
    }

    public static int monkeysLeft(int n, int m, int p, int k, int j) {

        int monkeysFromBanana = m / k;
        int monkeysFromPeanut = p / j;

        int total = monkeysFromBanana + monkeysFromPeanut;

        int leftoverBanana = m % k;
        int leftoverPeanut = p % j;

        // Edge case: one monkey can eat leftovers
        if (leftoverBanana > 0 || leftoverPeanut > 0) {
            total += 1;
        }

        int remaining = n - total;

        return Math.max(remaining, 0);
    }
}
