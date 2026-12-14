//leetcode number = 1672

// class Solution {
//     public int maximumWealth(int[][] accounts) {
//         int max = 0;

//         for (int i = 0; i < accounts.length; i++) {
//             int sum = 0;

//             for (int j = 0; j < accounts[i].length; j++) {
//                 sum += accounts[i][j];
//             }

//             max = Math.max(max, sum);
//         }

//         return max;
//     }
// }

//logic
// Each row is one customer, so find the largest row sum.

// Keep a variable max, starting at 0.
// For each customer (row), start a new sum at 0.
// Add all their bank balances (the values in that row) to sum.
// If sum is greater than max, update max.
// After checking every customer, return max.

// For [[1,5],[7,3],[3,5]], the row sums are 6, 10 and 8, so the answer is 10.

// This takes O(m × n) time and O(1) extra space.

//explanation

// Think of the grid as a table where each row is a person and each column is a bank.

//               Bank1  Bank2
// Customer 1      1      5     → 6
// Customer 2      7      3     → 10
// Customer 3      3      5     → 8

// A person's wealth is all the money in their row added together. You want the biggest of those totals.

// You need two variables:

// sum holds the current customer's total. It resets to 0 for each new customer, otherwise one person's money gets added to the next person's.
// max holds the highest total seen so far. It is never reset.
// Customer	sum	Is it bigger than max?	max
// Start			0
// 1	1 + 5 = 6	6 > 0, yes	6
// 2	7 + 3 = 10	10 > 6, yes	10
// 3	3 + 5 = 8	8 > 10, no	10

// The answer is 10.

// You use two loops: the outer one moves from customer to customer, and the inner one moves through that customer's banks. Every value is visited once, so the time is O(m × n).