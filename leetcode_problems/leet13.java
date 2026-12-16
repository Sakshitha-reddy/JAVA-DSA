//leet code 485
// class Solution {
//     public int findMaxConsecutiveOnes(int[] nums) {
//         int count=0;
//         int max=0;
//         for(int num:nums){
//             if(num==1){
//                 count++;
//             }
//             if(count>max){
//                 max=count;
//             }
//             if(num==0){
//                 count=0;
//             }
//         }
//         return max;
//     }
// }

//logic
// Idea: walk through the array, keeping a running count of 1s in a row. A 0 breaks the streak, so the count goes back to zero. Along the way, remember the longest streak you've seen.

// You need two variables:

// count is the length of the current streak.
// max is the longest streak so far.

// Steps:

// Start with count = 0 and max = 0.
// Loop through every num in nums.
// If num == 1, do count++, then if count > max, set max = count.
// Otherwise (it's a 0), set count = 0.
// After the loop, return max.

// Dry run on [1, 1, 0, 1, 1, 1]:

// num	count	max
// 1	1	1
// 1	2	2
// 0	0	2
// 1	1	2
// 1	2	2
// 1	3	3

// The answer is 3.

// Updating max inside the if matters: the array can end with 1s, as it does here, and you'd miss that last streak if you only updated max on seeing a 0.

// Complexity: O(n) time and O(1) extra space.