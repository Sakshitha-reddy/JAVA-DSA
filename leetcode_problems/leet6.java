//leetcode 1342

// class Solution {
//     public int numberOfSteps(int num) {
//         int steps=0;
//        while(num>0){
//         if(num%2==0){
//             num=num/2;
//         }else{
//             num=num-1;
//         }
//         steps=steps+1;
//        }
//        return steps;
//     }
    
// }

//logic
// Start a counter steps = 0.
// While num is greater than 0:
// If num is even (num % 2 == 0), divide it by 2.
// Else, subtract 1.
// Increase steps by 1.
// Return steps.

// If num is already 0, the loop never runs and the answer is 0.

// Time complexity is O(log num), since the number is halved at least once every two steps. Space is O(1).

//explanation

// The idea is to simply do what the problem says and count how many times you do it.

// steps starts at 0 because nothing has been done yet.
// The loop continues while num > 0, since reaching zero is the goal.
// num % 2 == 0 checks whether the number is even. Even numbers are halved, and odd numbers have 1 subtracted, which makes them even for the next round.
// Each round performs exactly one operation, so steps goes up by 1 each time.

// For example, with num = 14:

// Step	num before	Operation	num after
// 1	14	divide by 2	7
// 2	7	subtract 1	6
// 3	6	divide by 2	3
// 4	3	subtract 1	2
// 5	2	divide by 2	1
// 6	1	subtract 1	0

// num is now 0, so the loop stops and the answer is 6.