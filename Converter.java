import java.util.Stack;

/**
 * Expression Conversion Utility
 * Converts infix expressions to postfix and prefix notation
 */
public class Converter {

    /**
     * Returns the precedence of an operator
     * Higher number = higher precedence
     */
    static int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }

    /**
     * Converts infix expression to postfix notation
     * Uses the Shunting Yard algorithm
     * 
     * Algorithm:
     * 1. Scan expression left to right
     * 2. If operand (letter/digit) -> add to output
     * 3. If '(' -> push to stack
     * 4. If ')' -> pop until '(' found
     * 5. If operator -> pop operators with >= precedence, then push
     * 6. At end -> pop remaining operators
     */
    static String infixToPostfix(String exp) {
        String result = "";
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            // If operand (letter or digit), add directly to result
            if (Character.isLetterOrDigit(ch)) {
                result += ch;
            }
            // If '(', push to stack
            else if (ch == '(') {
                stack.push(ch);
            }
            // If ')', pop until '(' is found
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result += stack.pop();
                }
                stack.pop(); // Remove the '(' from stack
            }
            // If operator, handle precedence
            else {
                // Pop operators with higher or equal precedence
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch)) {
                    result += stack.pop();
                }
                // Push current operator to stack
                stack.push(ch);
            }
        }

        // Pop any remaining operators from stack
        while (!stack.isEmpty()) {
            result += stack.pop();
        }

        return result;
    }

    /**
     * Reverses a string
     * Used in the infix to prefix conversion process
     */
    static String reverse(String exp) {
        StringBuilder sb = new StringBuilder(exp);
        return sb.reverse().toString();
    }

    /**
     * Converts infix expression to prefix notation
     * 
     * Algorithm (4 steps):
     * 1. Reverse the infix expression
     * 2. Swap '(' with ')' and vice versa
     * 3. Convert to postfix using infixToPostfix()
     * 4. Reverse the result to get prefix notation
     */
    static String infixToPrefix(String exp) {
        // Step 1: Reverse the infix expression
        exp = reverse(exp);

        // Step 2: Swap brackets
        // '(' becomes ')' and ')' becomes '('
        String temp = "";
        for (int i = 0; i < exp.length(); i++) {
            if (exp.charAt(i) == '(')
                temp += ')';
            else if (exp.charAt(i) == ')')
                temp += '(';
            else
                temp += exp.charAt(i);
        }

        // Step 3: Convert to postfix (now using modified expression)
        String postfix = infixToPostfix(temp);

        // Step 4: Reverse to get prefix
        return reverse(postfix);
    }

    public static void main(String[] args) {
        String infix = "(A+B)*C";

        System.out.println("Infix: " + infix);
        System.out.println("Postfix: " + infixToPostfix(infix));
        System.out.println("Prefix: " + infixToPrefix(infix));
    }
}
