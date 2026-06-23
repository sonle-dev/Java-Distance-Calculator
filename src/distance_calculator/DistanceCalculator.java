package distance_calculator;
import java.util.Scanner;

public class DistanceCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //  Nhập dữ liệu vận tốc và thời gian
        System.out.print("Vận tốc = ");
        double speed = Double.parseDouble(scanner.nextLine());

        System.out.print("Thời gian = ");
        double time = Double.parseDouble(scanner.nextLine());

        // Kiểm tra điều kiện ràng buộc: Vận tốc và Thời gian không được nhỏ hơn 0
        if (speed < 0 || time < 0) {
            System.out.println("Vận tốc và thời gian phải lớn hơn hoặc bằng 0!");
        } else {
            //  Tính quãng đường theo công thức: Quãng đường = Vận tốc x Thời gian
            double distance = speed * time;
            //  In kết quả ra màn hình
            if (distance == (long) distance) {
                System.out.printf("Quãng đường = %d (km)\n", (long) distance);
            } else {
                System.out.printf("Quãng đường = %.2f (km)\n", distance);
            }
        }
    }
}