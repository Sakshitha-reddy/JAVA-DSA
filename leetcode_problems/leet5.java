//leetcode 412

// class Solution {
//     public List<String> fizzBuzz(int n) {
//         List<String> answer=new ArrayList<>();
//         for(int i=1;i<=n;i++){
//             if(i%3==0 && i%5==0){
//                 answer.add("FizzBuzz");
//             }else if(i%3==0){
//                 answer.add("Fizz");
//             }else if(i%5==0){
//                 answer.add("Buzz");
//             }else{
//                 answer.add(String.valueOf(i));
//             }
//         }
//         return answer;
//     }
// }

//logic

// Create an empty list answer.
// Loop i from 1 to n, including n.
// For each i, check in this order:
// If i is divisible by both 3 and 5 (that is, i % 15 == 0), add "FizzBuzz".
// Else if i % 3 == 0, add "Fizz".
// Else if i % 5 == 0, add "Buzz".
// Else add i as a string.
// Return answer.

// The order matters: check the combined case first, otherwise 15 would match the "divisible by 3" condition and give only "Fizz".

// Time complexity is O(n), and extra space is O(1) apart from the output list.