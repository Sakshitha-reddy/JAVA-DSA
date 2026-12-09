// leetcode number=2769



// class Solution {
//     public int theMaximumAchievableX(int num, int t) {
//         return num+2*t;
//     }
// }

//this is the leetcode problem which i have done 

//explanation

// We want the largest x that can become equal to num in at most t operations. Each operation moves x by 1 and num by 1, and you choose the directions.

// What one operation does to the gap

// Let the gap be x - num. If x is bigger than num, the best move is to decrease x by 1 and increase num by 1. Both moves shrink the gap, so the gap drops by 2 per operation.

// Working backwards

// For x and num to be equal after t operations, the starting gap can be at most 2t, because each operation closes at most 2. The largest allowed gap is exactly 2t, so:

// x - num = 2t, which gives x = num + 2t

// Example: num = 4, t = 1

// Start with x = 6.
// Do one operation: x goes to 5 and num goes to 5.
// They are equal, so x = 6 is achievable.
// x = 7 would need a gap of 3, but one operation closes only 2, so 6 is the maximum.

//logic

// Logic:

// Each operation changes the gap between x and num by 2: you move x by 1 and num by 1 in opposite directions (x down, num up), closing the gap by 2. To make x as large as possible, start from x = num and work backwards: each operation lets x start 2 higher than num and still meet it.

// So the maximum is num + 2 * t.

// Check: num = 4, t = 1 → 4 + 2 = 6 ✓