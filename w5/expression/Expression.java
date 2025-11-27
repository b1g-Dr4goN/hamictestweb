package w5.expression;

import java.util.Stack;

public class Expression {

    public boolean isValidExpr(String expr) {
        int len = expr.length();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < len; i++) {
            if (expr.charAt(i) == '(')
                st.push(expr.charAt(i));
            else if (expr.charAt(i) == ')') {
                if (st.empty())
                    return false;
                st.pop();
            }
        }
        return st.empty();
    }

    public static void main(String[] args) {

        Expression expr = new Expression();
        String f = "a+b-c(3+a)";
        System.out.println(expr.isValidExpr(f));

    }

}
