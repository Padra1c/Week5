package ie.atu;

public class Calculator {

    public int add(int firstNum, int secondNum) {
        long result = (long) firstNum + secondNum;

        if (result >= Integer.MAX_VALUE) {
            throw new ArithmeticException("Integer underflow");
        }
        return (int) result;
    }

    public int subtract(int firstNum, int secondNum) {
        long result = (long) firstNum - secondNum;
        if (result <= Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer underflow");
        }
        return (int) result;
    }

    public int multiply(int firstNum, int secondNum) {
        long result = (long) firstNum * (long) secondNum;
        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer underflow");
        }
        return (int) result;
    }

    public int divide(int firstNum, int secondNum) {
        if (secondNum == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return firstNum / secondNum;
    }
}

