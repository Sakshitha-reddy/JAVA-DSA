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

//explanation
// Why temp? The loop keeps chopping digits off until nothing is left. If you did that to num itself, you'd lose the original number needed for num % digit.

// Why digit != 0? In Java, num % 0 throws an ArithmeticException. Because && stops as soon as the first condition is false, the division never runs for a 0. This problem's constraints say num contains no zero digits, so the check is just a safety measure here.

// Dry run with num = 1248

// temp	digit	1248 % digit	count
// 1248	8	0	1
// 124	4	0	2
// 12	2	0	3
// 1	1	0	4

// All four digits divide 1248, so the answer is 4.