package Chuong2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class BT4_Phan2 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        System.out.println("Nhập n :");
        int n = Integer.parseInt(sc.nextLine());
        for(int i = 0; i<n ; i++){
            System.out.println("Số thứ " + (i +1 )+ ":");
            ds.add(Integer.parseInt(sc.nextLine()));
        }
        Collections.sort(ds);
        System.out.println("tăng dần:" + ds);
        Collections.sort(ds, Collections.reverseOrder());
        System.out.println("Giảm dần:" + ds);
    }
}
