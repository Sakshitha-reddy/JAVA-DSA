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