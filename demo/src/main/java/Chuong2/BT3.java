package Chuong2;

import java.util.Scanner;

public class BT3 {
    int x;
    int y;

    public BT3(int x, int y){
        this.x = x;
        this.y = y;

    }
    public int tong(){
        return x + y;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập x :");
        int x = sc.nextInt();
        System.out.println("Nhập y : ");
        int y = sc.nextInt();

        BT3 pt = new BT3(x, y);
        System.out.println("Tổng " + x + "+ " + y + " = " + pt.tong());
    }
}
