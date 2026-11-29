public interface Calculator {

    double add(double a, double b);

    double subtract(double a, double b);

    double multiply(double a, double b);

    double divide(double a, double b);

    double squareRoot(double a);

    double power(double a, double b);

    double sin(double angle);

    double cos(double angle);

    double tan(double angle);

    double modulus(double a, double b);

    double factorial(int n);

    double logarithm(double a);

    double naturalLog(double a);
    
    void setAngleMode(boolean degreeMode);
    }