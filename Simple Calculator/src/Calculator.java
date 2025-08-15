import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Calculator {

    public double calculate(Operation op, double... numbers){
        if(numbers.length == 0) return 0;
        double result = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            switch(op){
                case ADD : result += numbers[i];
                break;
                case SUBTRACT : result -= numbers[i];
                break;
                case MULTIPLY : result *= numbers[i];
                break;
                case DIVIDE :
                    if(numbers[i] == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    result /= numbers[i];
                    break;

            }
        }
        return result;
    }
    public double sum(double... numbers){
        return calculate(Operation.ADD, numbers);
    }
    public double subtract(double... numbers){
        return calculate(Operation.SUBTRACT, numbers);
    }
    public double multiply(double... numbers){
        return calculate(Operation.MULTIPLY, numbers);
    }
    public double divide(double... numbers){
        return calculate(Operation.DIVIDE, numbers);
    }


    private List<String> tokenize (String expr){
        List <String> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();

        for(char c : expr.toCharArray()){
            if(Character.isDigit(c) || c == '.'){
                number.append(c);
            }else if("+-*/^s".indexOf(c) >= 0){
                if(!number.isEmpty()){
                    tokens.add(number.toString());
                    number.setLength(0);
                }
                tokens.add(String.valueOf(c));
            }

        }
        if(!number.isEmpty()){
            tokens.add(number.toString());
        }
        return tokens;
    }

    public List<String> toRPN(List<String> tokens){
        List<String> output = new ArrayList<>();
        Stack<String> ops = new Stack<>();
        //precedence map to maintain operator's priority
        Map<String, Integer> precedence = Map.of(
                "+", 1,
                "-", 1,
                "*",2,
                "/",2,
                "^", 3,
                "s", 4
        );
        for(String token : tokens){
            if (token.matches("\\d+(\\.\\d+)?")){
                output.add(token);
            } else if(precedence.containsKey(token)){
                while(!ops.isEmpty() && precedence.containsKey(ops.peek()) && precedence.get(ops.peek()) >= precedence.get(token)){
                    output.add(ops.pop());
                }
                ops.push(token);
            }
        }
        while(!ops.isEmpty()){
            output.add(ops.pop());
        }
    return output;
    }


    public double evalRPN(List<String> rpn){
        Stack<Double>  stack = new Stack<>();
        for(String token : rpn){
            if(token.matches("\\d+(\\.\\d+)?")){
                stack.push(Double.parseDouble(token));
            } else if (token.equals("s")) {
                Double num = stack.pop();
                stack.push(Math.sqrt(num));
            } else{
                double b = stack.pop();
                double a = stack.pop();
                switch(token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                    case "^":
                        stack.push(Math.pow(a, b));
                    break;
                  //  case "s":  stack.push(Math.sqrt(b)); break;

                }
                }
            }
        return stack.pop();
    }

    public double calculateExpression(String expr){
        List<String> tokens = tokenize(expr);
        List<String> rpn = toRPN(tokens);
        return evalRPN(rpn);
    }
}
