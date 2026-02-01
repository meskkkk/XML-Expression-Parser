package project;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Project {

    public static void main(String[] args) {
        try {
            //Open the XML file for reading using FileReader
            FileReader fileReader = new FileReader("E:\\mesk\\project.xml.txt");
            //Wrap the FileReader in a BufferedReader for efficient reading
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            Stack stack1 = new Stack();
            Stack stack2 = new Stack();
            StringBuilder expression = new StringBuilder();
            String line;
            int openTag = 0;
            int closeTag = 0;
            //Read each line of the XML file using BufferedReader
            while ((line = bufferedReader.readLine()) != null) {

                //this line of code extracts the substring between the opening and closing double quotes in the line
                if (line.contains("<o")) {
                    String values = line.substring(line.indexOf("\"") + 1, line.lastIndexOf("\""));
                    char c = values.charAt(0);
                    if (Character.isDigit(c)) {
                        System.out.println("exiting system due to type mismatching in the file");
                        System.exit(0);
                    } else {
                        expression.append(values);
                        stack1.push(values);
                        stack2.push(values);

                    }
                }
                if (line.contains("<a")) {
                    String values = line.substring(line.indexOf("\"") + 1, line.lastIndexOf("\""));
                    char c = values.charAt(0);
                    if (!Character.isDigit(c)) {
                        System.out.println("exiting system due to type mismatching in the file");
                        System.exit(0);
                    } else {
                        expression.append(values);
                        stack1.push(values);
                        stack2.push(values);

                    }

                }
                if (!line.endsWith(">")) {
                    System.out.println("tag is missing");
                }
                if (line.contains("<expr")) {
                    openTag++;
                }
                if (line.contains("</expr>")) {
                    closeTag++;
                }
            }

            if (openTag == closeTag) {
                System.out.println("expression is balanced");
            } else {
                System.out.println("expression is not balanced");
            }

            System.out.println("prefix expression: " + expression);
            System.out.println("infix expression: " + prefixToInfix(stack1));
            System.out.println("result= " + infixEvaluation(stack2));

        } catch (IOException e) {
            System.out.println(e.getMessage()); // Handle IOException if file reading fails
        }
    }

    public static Object prefixToInfix(Stack stack) {
        Stack evaluating = new Stack();
        while (!stack.isEmpty()) {
            String value = (String) stack.pop();
            char c = value.charAt(0);
            if (Character.isDigit(c)) {
                evaluating.push(value);
            } else {
                Object operand1 = evaluating.pop();
                Object operand2 = evaluating.pop();
                String infix = "(" + operand1 + c + operand2 + ")";
                evaluating.push(infix);
            }
        }

        return evaluating.top();
    }

    public static Object infixEvaluation(Stack stack) {
        Stack evaluating = new Stack();
        while (!stack.isEmpty()) {
            String value = (String) stack.pop();
            char c = value.charAt(0);
            if (Character.isDigit(c)) {
                evaluating.push(StringToInt(value));
            } else {
                int operand2 = (int) evaluating.pop();
                int operand1 = (int) evaluating.pop();
                int result = performOperation(c, operand1, operand2);
                evaluating.push(result);
            }
        }
        return evaluating.top();
    }

    public static int StringToInt(String string) {
        int result = 0;
        int index = 0;
        int len = string.length();

        while (index < len) {
            char c = string.charAt(index++);
            result = result * 10 + (c - '0');
        }
        return result;
    }

    private static int performOperation(char operator, int operand1, int operand2) {
        switch (operator) {
            case '+':
                return operand1 + operand2;
            case '-':
                return operand1 - operand2;
            case '*':
                return operand1 * operand2;
            case '/':
                if (operand2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1 / operand2;
            case '%':
                return operand1 % operand2;
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }
}
