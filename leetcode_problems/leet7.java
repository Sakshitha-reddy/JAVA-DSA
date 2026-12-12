//leet code= 1523

// class Solution {
//     public int countOdds(int low, int high) {
//         return (high+1)/2 - low/2;
//     }
// }

//logic
// This works because:

// (high + 1) / 2 is the number of odd numbers from 0 to high.
// low / 2 is the number of odd numbers below low.
// Subtracting them leaves the odd numbers from low to high.

// For low = 3, high = 7, that's 8/2 - 3/2 = 4 - 1 = 3. For low = 8, high = 10, it's 11/2 - 8/2 = 5 - 4 = 1.

// This runs in O(1) time. If you saw an error or a failed result after submitting, send me a screenshot of it.


//explanation
// The idea is to count the odd numbers up to high, then remove the ones that come before low.

// Step 1: How many odd numbers are there from 1 to n?

// Every second number is odd, so the answer is (n + 1) / 2 using integer division.

// n	odd numbers	(n + 1) / 2
// 4	1, 3	5/2 = 2
// 5	1, 3, 5	6/2 = 3
// 7	1, 3, 5, 7	8/2 = 4

// Step 2: Apply it to a range

// Take low = 3, high = 7:

// Odd numbers from 1 to 7 are 1, 3, 5, 7, so there are 4.
// We don't want those before 3, which is just 1, so there is 1.
// The answer is 4 − 1 = 3.

// Step 3: Why low / 2?

// "Before low" means from 1 to low - 1. Put n = low - 1 into the formula:

// (low - 1 + 1) / 2 = low / 2