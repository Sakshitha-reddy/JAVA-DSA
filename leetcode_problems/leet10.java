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

