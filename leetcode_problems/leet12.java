//leetcode number 1295

// class Solution {
//     public int findNumbers(int[] nums) {
            
//         int result=0;
//         for(int num:nums){
//             int digits=0;
//             while(num>0){
//                 num=num/10;
//                 digits++;
//             }
//             if(digits%2==0){
//                 result++;
//             }
//         }
//         return result;
//     }
// }

//logic 
// Idea: check each number, count its digits, and if that count is even, add 1 to your answer.

// How to count digits: dividing an integer by 10 removes its last digit. Keep dividing until the number becomes 0, and count how many times you did it.

// For 345: 345 → 34 → 3 → 0. That's 3 steps, so 3 digits (odd).

// Steps:

// Start with result = 0.
// Loop through every num in nums.
// Set digits = 0 for that number (reset it each time).
// While num > 0, do num = num / 10 and digits++.
// If digits % 2 == 0, do result++.
// After the loop, return result.

// Dry run on [12, 345, 2, 6, 7896]:

// Number	Digits	Even?	Result
// 12	2	yes	1
// 345	3	no	1
// 2	1	no	1
// 6	1	no	1
// 7896	4	yes	2

// Complexity: O(n × d) time, where d is the number of digits, and O(1) extra space. Since d is very small here, it's effectively O(n).

// Try writing it in Java from these steps, and paste your code here if you get stuck or want it checked.

//explanation
// The code has two loops: the outer one picks each number, and the inner one counts its digits.

// java
// int result = 0;

// This keeps track of how many numbers have an even number of digits. It's outside the loop so it isn't reset.

// java
// for (int num : nums) {

// This takes the numbers from the array one at a time. For [12, 345], num is first 12, then 345.

// java
// int digits = 0;

// This is the digit counter. It's inside the loop so each new number starts from 0.

// java
// while (num > 0) {
//     num = num / 10;
//     digits++;
// }

// In Java, dividing one int by another drops the decimal part, so each division removes the last digit. For num = 345:

// Step	num before	num after	digits
// 1	345	34	1
// 2	34	3	2
// 3	3	0	3

// Now num is 0, so the loop stops.

// java
// if (digits % 2 == 0) {
//     result++;
// }

// % gives the remainder. If digits divided by 2 leaves 0, it's even, so we count that number. For 345, 3 % 2 is 1, so it isn't counted.

// java
// return result;

// After all the numbers are checked, this returns the total. For Example 1, that's 2 (12 and 7896).