package Chuong2;

import java.util.Scanner;

public class BT2 {
    String hoTen;
    String cccd;

    public BT2(String hoTen,String cccd){
        this.hoTen = hoTen;
        this.cccd = cccd;
    }
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập họ tên : ");
        hoTen= sc.nextLine();
        System.out.println("Nhập căn cước công dân ");
        cccd = sc.nextLine();

    }
    public void xuat(){
        System.out.println("Họ tên : " + hoTen);
        System.out.println("Căn cước công dân " +cccd);
    }
    public static void main(String[] args){
        BT2 A1 = new BT2("", "");
        A1.nhap();
        A1.xuat();
    } 
}
