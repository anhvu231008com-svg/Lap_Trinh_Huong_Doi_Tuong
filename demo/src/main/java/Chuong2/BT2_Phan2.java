package Chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class BT2_Phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> ds = new ArrayList<>();

        System.out.print("Nhập n: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập số thứ " + (i + 1) + ": ");
            ds.add(Double.parseDouble(sc.nextLine()));
        }

        // 1. Xuất danh sách
        System.out.println("Danh sách: " + ds);

        // 2. Tính tổng
        double tong = 0;
        for (double x : ds) {
            tong += x;
        }
        System.out.println("Tổng: " + tong);

        // 3. Tính trung bình cộng
        if (ds.size() > 0) {
            System.out.println("Trung bình cộng: " + tong / ds.size());
        } else {
            System.out.println("Danh sách rỗng, không tính được trung bình.");
        }
        sc.close();
    }

}