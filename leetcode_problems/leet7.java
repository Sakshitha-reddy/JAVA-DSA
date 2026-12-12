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