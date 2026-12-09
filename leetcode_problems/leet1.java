// leetcode number=2413


// class Solution {
//     public int smallestEvenMultiple(int n) {
//         return(n%2==0?n:2*n);
//     }
// }

//explanation
// We need the smallest positive number that both 2 and n divide evenly (the LCM of 2 and n).

// Case 1: n is even (e.g., n = 6)
// n is already divisible by 2, so n itself is a multiple of both. Nothing smaller than n can be a multiple of n, so the answer is n.
// Example: n = 6 → answer 6.

// Case 2: n is odd (e.g., n = 5)
// An odd number isn't divisible by 2, so n alone doesn't work. The next multiple of n is 2n, which is divisible by n (obviously) and by 2 (because it has a factor of 2). Since n fails and 2n works, 2n is the smallest.
// Example: n = 5 → answer 10.

// Why this is correct: Any common multiple must be a multiple of n, so the candidates are n, 2n, 3n... You only need to check the first two: n works if it's even, otherwise 2n works.

// Complexity: O(1) time and space, since it's a single check.

//logic

// Logic:

// The answer must be a multiple of both 2 and n.

// If n is even, it's already a multiple of 2, so the answer is n.
// If n is odd, the smallest common multiple is n * 2.

// So: if n % 2 == 0 return n, else return n * 2.

// (Equivalent one-liner: n % 2 == 0 ? n : 2 * n.)