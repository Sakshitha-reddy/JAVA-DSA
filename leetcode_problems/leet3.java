//leetcode 1281

// class Solution {
//     public int subtractProductAndSum(int n) {
//         int product=1;
//         int sum=0;
//         while(n>0){
//             int last=n%10;
//             product=product*last;
//             sum=sum+last;
//             n=n/10;
//         }
//         return (product-sum);
//     }
// }


//logic
// Start with product = 1 and sum = 0.
// While n is greater than 0:
// Get the last digit using n % 10.
// Multiply it into product.
// Add it to sum.
// Remove the last digit using n / 10.
// Return product - sum.

//explanation
// The idea is the same digit-peeling loop as in your previous problem, but this time you do two things with each digit: multiply and add.

// Why these starting values? product starts at 1 because starting at 0 would keep it 0 forever (anything × 0 = 0). sum starts at 0 because adding 0 changes nothing.

// Getting the digits: n % 10 gives the last digit, and n / 10 removes it. For 234, you get 4, then 3, then 2. The order doesn't matter, since multiplication and addition give the same result either way.

// Dry run with n = 234

// n	digit	product	sum
// 234	4	1 × 4 = 4	0 + 4 = 4
// 23	3	4 × 3 = 12	4 + 3 = 7
// 2	2	12 × 2 = 24	7 + 2 = 9

// Now n is 0, so the loop stops. The result is 24 - 9 = 15, which matches Example 1.

// You don't need a copy of n this time, because you never use the original value after breaking it apart.