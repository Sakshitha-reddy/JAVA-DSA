//leet code:1431

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for (int c : candies) {
            max = Math.max(max, c);
        }

        List<Boolean> result = new ArrayList<>();
        for (int c : candies) {
            result.add(c + extraCandies >= max);
        }

        return result;
    }
}

//logic
// Logic:

// Find the maximum value in candies (call it max).
// Create a result list.
// For each kid i, check whether candies[i] + extraCandies >= max.
// If yes, add true.
// Otherwise, add false.
// Return the list.

// A kid has the greatest number of candies if, after receiving all the extra candies, they at least tie the current maximum. So you only need to compare each kid against max, not against every other kid.

// Complexity: Time O(n) (one pass to find max, one pass to build the result), Space O(n) for the output list.