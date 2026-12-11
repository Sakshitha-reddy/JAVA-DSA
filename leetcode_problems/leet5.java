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

//explanation

// The code builds the list one number at a time, from 1 to n.

// List<String> answer = new ArrayList<>(); creates an empty list to hold the results. An ArrayList grows as you add items.
// for (int i = 1; i <= n; i++) starts at 1 because the problem is 1-indexed, and <= n includes n itself.
// i % 15 == 0 uses %, which gives the remainder. A remainder of 0 means divisible, and a number divisible by both 3 and 5 is divisible by 15.
// The two else if branches handle numbers divisible by only 3 ("Fizz") or only 5 ("Buzz").
// String.valueOf(i) converts the number to a string, since the list only holds strings.
// return answer; returns the finished list.

// For example, with n = 5:

// i	Condition matched	Added
// 1	none	"1"
// 2	none	"2"
// 3	i % 3 == 0	"Fizz"
// 4	none	"4"
// 5	i % 5 == 0	"Buzz"

// The result is ["1","2","Fizz","4","Buzz"].