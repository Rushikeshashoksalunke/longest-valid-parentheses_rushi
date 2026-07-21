package task;

//task done by  rushi 
public class Solution {

    public int longestValidParentheses(String s) {
        int maxLen = 0;
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        stack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }
 
 public static void main(String[] args) {
        Solution solver = new Solution();

        // Case 1
        String s1 = "(()";
        System.out.println("Test 1 Result: " + solver.longestValidParentheses(s1)); 

        // Case 2
        String s2 = ")()())";
        System.out.println("Test 2 Result: " + solver.longestValidParentheses(s2)); 

        //Case 3
        String s3 = "";
        System.out.println("Test 3 Result: " + solver.longestValidParentheses(s3)); 
    }
}