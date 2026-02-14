package calculatorjavafx;

public class CalculatorLogic {
        public static double calcular(double a, double b, int operator) {
            switch (operator) {
                case 1:
                    return a + b;
                case 2:
                    return a - b;
                case 3:
                    return a * b;
                case 4:
                    if (b == 0) {
                        throw new ArithmeticException("Divisão por zero não é permitida");
                    }
                    return a / b;
                default:
                    throw new IllegalArgumentException("Operador inválido");
            }
        }
}
