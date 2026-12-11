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

