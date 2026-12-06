public class ScientificCalculator implements Calculator
 {

    @Override
    public double add(double a, double b) {
        return a + b;
    }

    @Override
    public double subtract(double a, double b) {
        return a - b;
    }

    @Override
    public double multiply(double a, double b) {
        return a * b;
    }

    @Override
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }

        return a / b;
    }
    @Override
public double squareRoot(double a) {
    if (a < 0) {
        throw new ArithmeticException("Cannot find square root of a negative number!");
    }

    return Math.sqrt(a);
}

@Override
public double power(double a, double b) {
    return Math.pow(a, b);
}

@Override
public double sin(double angle) {
    if (degreeMode) {
        angle = Math.toRadians(angle);
    }

    return Math.sin(angle);
}

@Override
public double cos(double angle) {
    if (degreeMode) {
        angle = Math.toRadians(angle);
    }

    return Math.cos(angle);
}

@Override
public double tan(double angle) {
    if (degreeMode) {
        angle = Math.toRadians(angle);
    }

    return Math.tan(angle);
    
}

@Override
public double modulus(double a, double b) {
    if (b == 0) {
        throw new ArithmeticException("Modulus by zero is not allowed!");
    }

    return a % b;
}

@Override
public double factorial(int n) {
    if (n < 0) {
        throw new ArithmeticException("Factorial of negative number is not allowed!");
    }

    double result = 1;

    for (int i = 1; i <= n; i++) {
        result = result * i;
    }

    return result;
}
private boolean degreeMode = true;
@Override
public void setAngleMode(boolean degreeMode) {
    this.degreeMode = degreeMode;
}
@Override
public double logarithm(double a) {
    if (a <= 0) {
        throw new ArithmeticException("Logarithm is defined only for positive numbers!");
    }

    return Math.log10(a);
}

@Override
public double naturalLog(double a) {
    if (a <= 0) {
        throw new ArithmeticException("Natural logarithm is defined only for positive numbers!");
    }

    return Math.log(a);
}

}