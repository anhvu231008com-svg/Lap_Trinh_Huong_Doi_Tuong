package Chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class BT1_Phan2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();

        System.out.print("Nhap n:");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i< n ; i++){
            System.out.println("Nhap so thu" + (i+1) + ":");
            ds.add(Integer.parseInt(sc.nextLine()));

        }
        System.out.println("danh sach:" + ds);
        System.out.println("So phan tu:" + ds.size());

    }
}
