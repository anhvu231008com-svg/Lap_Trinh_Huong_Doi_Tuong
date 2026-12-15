package Chuong2;

import java.util.Scanner;

public class BT6 {
    String tenSP;
    double donGia;
    double giamGia;

    public double getThueNhapKhau(){
        return donGia * 0.1;
    }
    public void Nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên sản phẩm");
        tenSP = sc.nextLine();
        System.out.println("Nhập đơn giá ");
        donGia = sc.nextDouble();
        System.out.println("Nhập giảm giá");
        giamGia = sc.nextDouble();


    }
    public void Xuat(){
        System.out.println("Tên sản phẩm "+ tenSP);
        System.out.println("Đơn giá " + donGia);
        System.out.println("Giảm giá" + giamGia);
        System.out.println("Thuế nhập khẩu " + getThueNhapKhau());
    }
    public static void main(String[] args){
        BT6 sp = new BT6();
        sp.Nhap();
        sp.Xuat();

    }

}
