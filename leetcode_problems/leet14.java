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