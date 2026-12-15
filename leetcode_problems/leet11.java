//leetcode number:2011
// class Solution {
//     public int finalValueAfterOperations(String[] operations) {
//         int x=0;
//         for(String op:operations){
//             if(op.charAt(1)=='+'){
//                 x++;
//             }else{
//                 x--;
//             }
//         }
//         return x;
//     }
// }

//logic
// This is LeetCode 2011. The logic is simpler than it looks.

// Key insight: every operation is exactly 3 characters long, and the middle character is always + or - in all four forms:

// ++X → middle is +
// X++ → middle is +
// --X → middle is -
// X-- → middle is -

// So you don't need to check which form it is. Just look at the middle character (charAt(1)).

// Steps:

// Start with x = 0.
// Loop through each string in operations.
// If charAt(1) == '+', increment x. Otherwise, decrement x.
// Return x.

//explanation

// Let me break it down from scratch.

// The problem in plain words

// You have a variable X that starts at 0. You're given a list of instructions, and each one either adds 1 or subtracts 1. After following all of them, what is X?

// The four instruction types

// Instruction	Meaning
// ++X	add 1
// X++	add 1
// --X	subtract 1
// X--	subtract 1

// ++X and X++ look different, but for this problem they do the same thing: increase by 1. Same for the two decrement forms.

// The trick: look at the middle character

// Write out the positions (index starts at 0):

// ++X  ->  + + X   (index 0, 1, 2)  -> middle is '+'
// X++  ->  X + +   (index 0, 1, 2)  -> middle is '+'
// --X  ->  - - X   (index 0, 1, 2)  -> middle is '-'
// X--  ->  X - -   (index 0, 1, 2)  -> middle is '-'

// In every case, the character at index 1 tells you the answer: + means add, - means subtract. So you never need to check all four forms separately.

// The code, line by line

// java
// int x = 0;

// Start the counter at 0, as the problem says.

// java
// for (String op : operations) {

// Go through each instruction one at a time. op is the current instruction, like "X++".

// java
// if (op.charAt(1) == '+') {
//     x++;
// } else {
//     x--;
// }

// charAt(1) grabs the middle character. If it's +, add 1 to x. Otherwise it must be -, so subtract 1.

// java
// return x;

// After all instructions are done, give back the final value.

// Walking through an example

// operations = ["--X", "X++", "X++"]

// Step	op	middle char	x after
// start			0
// 1	--X	-	-1
// 2	X++	+	0
// 3	X++	+	1

// Final answer: 1

// Why it's efficient

// You touch each instruction exactly once, so time is O(n). You only use one integer variable, so space is O(1).

// If any part is still unclear, tell me which line or idea and I'll go deeper.