package w5.postfix;

import java.util.Queue;
import java.util.Stack;

public class Solution {
    private double calculate(double a, double b, char operator) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0)
                    throw new ArithmeticException("Division by zero");
                return a / b;
            case '%':
                if (b == 0)
                    throw new ArithmeticException("Division by zero");
                return a % b;
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }

    private boolean isNumber(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Tính giá trị biểu thức được viết dưới dạng hậu tố
     * 
     * @param expression biểu thức hậu tố cần tính
     * @return giá trị biểu thức
     */
    public double evaluateReversePolishNotation(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        // TODO    
        Stack<Double> values = new Stack<>();

        for (String s : tokens) {
            if (s.isEmpty())
                continue;
            if (isNumber(s))
                values.push(Double.parseDouble(s));
            if (isOperator(s.charAt(0))) {
                double b = values.pop();
                double a = values.pop();
                values.push(calculate(a, b, s.charAt(0)));
            }
        }

        return values.pop();
    }
}
