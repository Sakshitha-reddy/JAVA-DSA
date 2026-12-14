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

//explanation
// A running sum at any position is the total of all numbers from the start up to that position.

// The slow way is to add everything from index 0 again for every position. For [1,2,3,4], you'd calculate 1, then 1+2, then 1+2+3, then 1+2+3+4. This repeats the same additions over and over.

// The smart way is to notice that each total already contains the previous one. To get 1+2+3, you don't need to add 1 and 2 again. You already have 3, so just add the new number: 3 + 3 = 6.

// So the rule is current = current + previous.

// Step	Index	Calculation	Array
// Start			[1,2,3,4]
// 1	1	2 + 1 = 3	[1,3,3,4]
// 2	2	3 + 3 = 6	[1,3,6,4]
// 3	3	4 + 6 = 10	[1,3,6,10]

// Why start at index 1? Index 0 has nothing before it, so its running sum is just itself. Starting at 0 would also make you look at index -1, which doesn't exist and causes an error in Java.

// Why is it efficient? You visit each element only once, so the time is O(n). You update the same array instead of creating a new one, so the extra space is O(1).