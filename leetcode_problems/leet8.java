//leetcode number=1920

// class Solution {
//     public int[] buildArray(int[] nums) {
//         int [] ans=new int[nums.length];
//         for(int i=0;i<nums.length;i++){
//             ans[i]=nums[nums[i]];
//         }
//         return ans;
//     }
// }

//logic
// The logic is a two-step lookup: for each position, read a number, then jump to the index that number points to.

// Take nums = [0, 2, 1, 5, 3, 4] and i = 3:

// Look at nums[3], which is 5.
// Go to index 5: nums[5] is 4.
// So ans[3] = 4.

// Repeat this for every i:

// Create an empty array ans with the same length as nums.
// Loop i from 0 to n-1.
// Set ans[i] = nums[nums[i]].
// Return ans.

// Why do we need a separate array? If you write directly into nums, you overwrite values that later steps still need. Here, nums[1] = nums[nums[1]] changes nums[1] from 2 to 1. When you later reach i = 2, nums[nums[2]] reads nums[1] and gets 1 instead of the original 2, which is wrong. Writing into ans keeps the original array unchanged.