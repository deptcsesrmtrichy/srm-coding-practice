// Simple Array Sum
// https://www.hackerrank.com/challenges/simple-array-sum/problem
//
// Read every number and add it to the total.
// Time: O(n)  Space: O(1)

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = input.nextInt();
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += input.nextInt();
        }
        System.out.println(total);
    }
}
