//leetcode 2520
// class Solution {
//     public int countDigits(int num) {
//         int count = 0;
//         int temp = num; 
        
//         while (temp > 0) {
//             int digit = temp % 10;      
//             if (digit != 0 && num % digit == 0) { 
//                 count++;
//             }
//             temp = temp / 10;           
//         }
        
//         return count;
//     }
// }


//logic
// Logic
// Start with count = 0 and copy num into temp.
// While temp is greater than 0:
// Get the last digit using temp % 10.
// If the digit isn't 0 and num % digit == 0, add 1 to count.
// Remove the last digit using temp / 10.
// Return count.