package refactor_giai_ptb2;

import java.util.Scanner;

public class QuadraticEquationSolver {

    // Lớp nội bộ đại diện cho kết quả giải phương trình
    public static class EquationResult {
        public enum Type {
            INFINITE_SOLUTIONS,
            NO_SOLUTION,
            ONE_SOLUTION,       // Khi a = 0, bx + c = 0
            DOUBLE_ROOT,        // Nghiệm kép khi delta = 0
            TWO_DISTINCT_ROOTS  // 2 nghiệm phân biệt khi delta > 0
        }

        private final Type type;
        private final Double x1;
        private final Double x2;

        public EquationResult(Type type) {
            this(type, null, null);
        }

        public EquationResult(Type type, Double x1) {
            this(type, x1, null);
        }

        public EquationResult(Type type, Double x1, Double x2) {
            this.type = type;
            this.x1 = x1;
            this.x2 = x2;
        }

        public Type getType() {
            return type;
        }

        public Double getX1() {
            return x1;
        }

        public Double getX2() {
            return x2;
        }
    }

    /**
     * Hàm nhập các hệ số a, b, c từ bàn phím.
     */
    public static double[] inputCoefficients() {
        Scanner scanner = new Scanner(System.in);
        double[] coefficients = new double[3];

        System.out.println("=== GIẢI PHƯƠNG TRÌNH BẬC HAI: ax^2 + bx + c = 0 ===");
        System.out.print("Nhập hệ số a: ");
        if (scanner.hasNextDouble()) {
            coefficients[0] = scanner.nextDouble();
        }
        System.out.print("Nhập hệ số b: ");
        if (scanner.hasNextDouble()) {
            coefficients[1] = scanner.nextDouble();
        }
        System.out.print("Nhập hệ số c: ");
        if (scanner.hasNextDouble()) {
            coefficients[2] = scanner.nextDouble();
        }
        
        return coefficients;
    }

    /**
     * Hàm tính delta = b^2 - 4ac.
     */
    public static double calculateDelta(double a, double b, double c) {
        return b * b - 4 * a * c;
    }

    /**
     * Hàm xét nghiệm của phương trình.
     */
    public static EquationResult solve(double a, double b, double c) {
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    return new EquationResult(EquationResult.Type.INFINITE_SOLUTIONS);
                } else {
                    return new EquationResult(EquationResult.Type.NO_SOLUTION);
                }
            } else {
                return new EquationResult(EquationResult.Type.ONE_SOLUTION, -c / b);
            }
        } else {
            double delta = calculateDelta(a, b, c);
            if (delta < 0) {
                return new EquationResult(EquationResult.Type.NO_SOLUTION);
            } else if (delta == 0) {
                return new EquationResult(EquationResult.Type.DOUBLE_ROOT, -b / (2 * a));
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                return new EquationResult(EquationResult.Type.TWO_DISTINCT_ROOTS, x1, x2);
            }
        }
    }

    /**
     * Hàm in kết quả, làm tròn nghiệm đến 1 chữ số sau dấu phẩy.
     */
    public static void printResult(EquationResult result) {
        if (result == null) {
            System.out.println("Kết quả không hợp lệ.");
            return;
        }

        switch (result.getType()) {
            case INFINITE_SOLUTIONS:
                System.out.println("Phương trình có vô số nghiệm.");
                break;
            case NO_SOLUTION:
                System.out.println("Phương trình vô nghiệm.");
                break;
            case ONE_SOLUTION:
                System.out.println("Vì a = 0, phương trình trở thành bậc nhất: bx + c = 0.");
                System.out.printf("Phương trình có 1 nghiệm duy nhất: x = %.1f\n", result.getX1());
                break;
            case DOUBLE_ROOT:
                System.out.printf("Phương trình có nghiệm kép: x1 = x2 = %.1f\n", result.getX1());
                break;
            case TWO_DISTINCT_ROOTS:
                System.out.println("Phương trình có 2 nghiệm phân biệt:");
                System.out.printf("x1 = %.1f\n", result.getX1());
                System.out.printf("x2 = %.1f\n", result.getX2());
                break;
        }
    }

    public static void main(String[] args) {
        // Nhập dữ liệu
        double[] coeffs = inputCoefficients();
        double a = coeffs[0];
        double b = coeffs[1];
        double c = coeffs[2];

        // Xét nghiệm
        EquationResult result = solve(a, b, c);

        // In kết quả
        printResult(result);
    }
}
