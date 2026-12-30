package Chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class BT3_Phan2 {
    int x;
    int y;

    public BT3_Phan2(int x , int y){
        this.x = x;
        this.y = y;
    }
    public int tinhTong(){
        return x + y ;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        for(int i = 0 ; i< 2 ; i++){
            System.out.print("Nhấp số thứ " + (i+1)+ ":");
            ds.add(Integer.parseInt(sc.nextLine()));

        }
        System.out.println("Danh sách :"+ ds);
        BT3_Phan2 pt = new BT3_Phan2(ds.get(0), ds.get(1));
        System.out.println("tổng:"+ pt.tinhTong());
    }
}
