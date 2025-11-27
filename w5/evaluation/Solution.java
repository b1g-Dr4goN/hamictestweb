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
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private int priority(char operator) {
        switch (operator) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            default:
                return 0;
        }
    }

    /**
     * Tính giá trị biểu thức số học có ngoặc () và các phép toán + - * /.
     * Giả định: mỗi ký tự (số, toán tử, ngoặc) được cách nhau bởi 1 dấu cách.
     * 
     * @param expression biểu thức cần tính
     * @return giá trị biểu thức
     */
    public double evaluate(String expression) {
        String[] data = expression.trim().split(" ");
        Stack<Double> values = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (String s : data) {
            if (s.isEmpty())
                continue;
            if (s.equals("(")) {
                operators.push('(');
            } else if (s.equals(")")) {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    double v2 = values.pop();
                    double v1 = values.pop();
                    char operator = operators.pop();
                    values.push(calculate(v1, v2, operator));
                }
                operators.pop();
            } else if (isOperator(s.charAt(0))) {
                char currentOperator = s.charAt(0);
                while (!operators.empty() && priority(operators.peek()) >= priority(currentOperator)) {
                    double v2 = values.pop();
                    double v1 = values.pop();
                    char operator = operators.pop();
                    values.push(calculate(v1, v2, operator));
                }
                operators.push(currentOperator);
            } else {
                values.push(Double.parseDouble(s));
            }
        }

        while (!operators.empty()) {
            double v2 = values.pop();
            double v1 = values.pop();
            char operator = operators.pop();
            values.push(calculate(v1, v2, operator));
        }

        return values.pop();
    }

}
