package Chuong2;

import java.util.Scanner;

public class BT7 {
    String tenSp;
    double donGia;
    double giamGia;

    double getThueThuNhap() {
        return donGia * 0.1;
    }

        void nhap(Scanner sc) {
        System.out.println("Ten san pham: ");
        tenSp = sc.nextLine();
        System.out.println("Don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.println("Giam gia: ");
        giamGia = Double.parseDouble(sc.nextLine());
    }

    void xuat() {
        System.out.println("Tên sản phẩm:" + tenSp);
        System.out.println("Đơn giá : " + donGia);
        System.out.println("Giảm giá:" + giamGia);
        System.out.println("Thuế thu nhập: " + getThueThuNhap());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BT7 sp1 = new BT7();
        BT7 sp2 = new BT7();
        sp1.nhap(sc);
        sp2.nhap(sc);
        sp1.xuat();
        sp2.xuat();
    }

}
