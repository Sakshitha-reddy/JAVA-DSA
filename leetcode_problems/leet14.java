//leet code number:1929

class Solution {
    public int[] getConcatenation(int[] nums) {
        
        int n=nums.length;
        int ans[]=new int[2*n];
        for(int i=0;i<n;i++){
            ans[i]=nums[i];
            ans[i+n]=nums[i];
        }
        return ans;
    }
}

//logic
// Logic:

// Let n = nums.length. Create a new array ans of size 2n.
// Loop i from 0 to n-1:
// Set ans[i] = nums[i]
// Set ans[i + n] = nums[i]
// Return ans.

// Each element is written twice in a single pass: once in the first half and once in the second half, offset by n.

// Complexity: Time O(n), Space O(n) for the output array.

//explanation
// The problem asks you to take an array and stick a copy of it onto its own end.

// Example: nums = [1, 2, 1], so n = 3 and the answer needs length 6.

// Think of ans as having two halves:

// First half (indices 0 to n-1): a copy of nums
// Second half (indices n to 2n-1): another copy of nums

// So for each index i in nums, the same value belongs in two places:

// ans[i] (its spot in the first half)
// ans[i + n] (the same spot, shifted over by n to land in the second half)

// Walkthrough:

// i	nums[i]	ans[i]	ans[i + 3]
// 0	1	ans[0] = 1	ans[3] = 1
// 1	2	ans[1] = 2	ans[4] = 2
// 2	1	ans[2] = 1	ans[5] = 1

// Result: [1, 2, 1, 1, 2, 1]

// Why i + n? The second copy starts right after the first copy ends. The first copy occupies indices 0..n-1, so the second starts at index n. Adding n to i moves you to the matching position in the second copy.

// Why one loop is enough: Each iteration fills in one slot in each half, so after n iterations both halves are complete. No need for two separate loops.

// Complexity: You visit each element once (O(n) time), and the output array holds 2n values (O(n)