//leetcode number:2011
// class Solution {
//     public int finalValueAfterOperations(String[] operations) {
//         int x=0;
//         for(String op:operations){
//             if(op.charAt(1)=='+'){
//                 x++;
//             }else{
//                 x--;
//             }
//         }
//         return x;
//     }
// }

//logic
// This is LeetCode 2011. The logic is simpler than it looks.

// Key insight: every operation is exactly 3 characters long, and the middle character is always + or - in all four forms:

// ++X → middle is +
// X++ → middle is +
// --X → middle is -
// X-- → middle is -

// So you don't need to check which form it is. Just look at the middle character (charAt(1)).

// Steps:

// Start with x = 0.
// Loop through each string in operations.
// If charAt(1) == '+', increment x. Otherwise, decrement x.
// Return x.