//leetcode number = 1480

// class Solution {
//     public int[] runningSum(int[] nums) {
//         for(int i=1;i<nums.length;i++){
//             nums[i]+=nums[i-1];
//         }
//         return nums;
//     }
// }

//logic

// Each element becomes itself plus the running sum before it.

// Start from the second element (index 1), since the first is already correct.
// Add the previous element to the current one, and store it in the current position.
// Repeat until the end of the array, then return the same array.

// For [1,2,3,4], the array changes like this: [1,3,3,4] → [1,3,6,4] → [1,3,6,10].

// This takes O(n) time and O(1) extra space.