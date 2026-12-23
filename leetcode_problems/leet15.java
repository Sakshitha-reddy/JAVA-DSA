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

        return result;//this returns the result
        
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

//explanation
// The problem asks: if you give all your extra candies to one kid, would that kid have the most candies (or tie for the most)? You answer this separately for every kid.

// Example: candies = [2, 3, 5, 1, 3], extraCandies = 3

// Step 1: Find the max. The kid with the most candies has 5, so max = 5.

// Step 2: Test each kid. Imagine giving that kid the extra candies, then ask: is the new total at least max?

// i	candies[i]	+ extra (3)	>= max (5)?	result[i]
// 0	2	5	yes	true
// 1	3	6	yes	true
// 2	5	8	yes	true
// 3	1	4	no	false
// 4	3	6	yes	true

// Result: [true, true, true, false, true]

// Why compare only with max? If a kid's new total is at least as big as the current largest pile, then it is at least as big as every other kid's pile too. Checking against the single biggest value covers everyone, so there's no need for a nested loop comparing each kid with all the others.

// Why >= and not >? The problem says multiple kids can have the greatest number. Tying with the max counts as "greatest," so equal is enough.

// Why find max first? The extra candies go to only one kid at a time, so everyone else keeps their original count. That means the max to beat never changes, and you can compute it once up front.

// Complexity: One pass to find the max (O(n)) plus one pass to build the answer (O(n)) gives O(n) time. The result list holds n booleans, so O(n) space.