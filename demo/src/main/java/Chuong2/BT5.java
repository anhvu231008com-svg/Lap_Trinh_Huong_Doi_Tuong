package Chuong2;

import java.util.Scanner;

public class BT5 {
    int Dai;
    int Rong;

    public BT5(){
        Dai =0;
        Rong =0;

    }
    public BT5(int Dai, int Rong){
        this.Dai = Dai;
        this.Rong = Rong;


    }
    public void ghi_hcn(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập chiều dài ");
        Dai = sc.nextInt();
        System.out.println("Nhập chiều rộng ");
        Rong = sc.nextInt();

    }
    public int dien_tich(){
        return Dai * Rong;

    }
    public void isSquare(){
        if(Dai == Rong)
            System.out.println("Ban vua nhap hinh vuong");
        else
            System.out.println("Ban vua nhap hinh chu nhat");
    }
    public static void main(String[] args){
        BT5 h = new BT5();
        h.ghi_hcn();
        System.out.println("Diện tích : " + h.dien_tich());
        h.isSquare();
    }
}
