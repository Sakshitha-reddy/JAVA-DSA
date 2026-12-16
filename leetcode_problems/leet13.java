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

//explanation

// Think of it as counting a winning streak: each 1 is a win that extends it, and each 0 is a loss that ends it. You want the longest streak you ever had.

// Why two variables? count only knows about the streak you're in right now, and it gets wiped at every 0. max saves your best result so it isn't lost when that happens.

// Following [1, 1, 0, 1, 1, 1]:

// First two elements (1, 1): the streak grows to 2. That's the best so far, so max = 2.
// Third element (0): the streak breaks, so count = 0. max stays 2.
// Fourth and fifth (1, 1): a new streak grows to 2. It only ties the best, so nothing changes.
// Sixth (1): the streak reaches 3, which beats 2, so max = 3.

// Why check count > max? It means max changes only when the current streak beats the old record. So a later, shorter streak can never overwrite a longer one.

// Why is it fast? You look at each element just once and store only two numbers.