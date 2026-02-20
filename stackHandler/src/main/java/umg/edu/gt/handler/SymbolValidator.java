package umg.edu.gt.handler;

import umg.edu.gt.stack.MyStack;

public class SymbolValidator {

    public static boolean validate(String expression) {
        MyStack stack = new MyStack();

        for (char ch : expression.toCharArray()) {

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }

            if (ch == ')' || ch == ']' || ch == '}') {

                if (stack.isEmpty()) return false;

                char open = stack.pop();

                if (!matches(open, ch)) return false;
            }
        }

        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }
}