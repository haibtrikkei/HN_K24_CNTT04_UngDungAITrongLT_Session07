package khoi_monolithic;

import java.util.Scanner;

public class QuadraticEquation {

    public static void main(String[] args) {
        // 1. Khai báo Scanner và các biến hệ số
        Scanner scanner = new Scanner(System.in);
        double a = 0, b = 0, c = 0;

        // 2. Nhập dữ liệu từ bàn phím
        System.out.println("=== GIẢI PHƯƠNG TRÌNH BẬC HAI: ax^2 + bx + c = 0 ===");
        System.out.print("Nhập hệ số a: ");
        if (scanner.hasNextDouble()) {
            a = scanner.nextDouble();
        }
        System.out.print("Nhập hệ số b: ");
        if (scanner.hasNextDouble()) {
            b = scanner.nextDouble();
        }
        System.out.print("Nhập hệ số c: ");
        if (scanner.hasNextDouble()) {
            c = scanner.nextDouble();
        }
        scanner.close();

        // 3. Giải và biện luận phương trình
        if (a == 0) {
            // Khi a = 0, phương trình trở thành bx + c = 0
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Phương trình có vô số nghiệm.");
                } else {
                    System.out.println("Phương trình vô nghiệm.");
                }
            } else {
                double x = -c / b;
                System.out.println("Vì a = 0, phương trình trở thành bậc nhất: bx + c = 0.");
                System.out.printf("Phương trình có 1 nghiệm duy nhất: x = %.1f\n", x);
            }
        } else {
            // Khi a != 0, tính delta
            double delta = b * b - 4 * a * c;
            System.out.println("Delta = " + delta);

            // Xét nghiệm phương trình bậc 2 dựa trên delta
            if (delta < 0) {
                System.out.println("Phương trình vô nghiệm.");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.printf("Phương trình có nghiệm kép: x1 = x2 = %.1f\n", x);
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Phương trình có 2 nghiệm phân biệt:");
                System.out.printf("x1 = %.1f\n", x1);
                System.out.printf("x2 = %.1f\n", x2);
            }
        }
    }
}
