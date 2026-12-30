package Chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import javax.lang.model.type.ArrayType;

public class BT5_Phan2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> list = new ArrayList<>();

    public static void main(String[] args) {
        menu();
    }

    static void menu() {
        int chon;
        do {
            System.out.println("\n1. Nhập danh sách họ tên");
            System.out.println("2.Xuất danh sách");
            System.out.println("3.Xuất danh sách ngẫu nhiên");
            System.out.println("4.Sắp xếp  giảm dần và xuất");
            System.out.println("5.Tìm và xoá họ tên ");
            System.out.println("6.Kết thúc");
            System.out.println("Chọn:");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    ngaunhien();
                    break;
                case 4:
                    sapxep();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Kết thúc");
                    break;
                default:
                    System.out.println("Cọn từ 1 đến 6");
            }
        } while (chon != 6);
        {

        }

    }

    static void nhap() {
        System.out.println("Số người:");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Họ tên" + (i + 1) + ":");
            list.add(sc.nextLine());
        }
    }

    static void xuat() {
        for (String ten : list) {
            System.out.println(ten);
        }
    }

    static void ngaunhien() {
        Collections.shuffle(list);
        xuat();
    }

    static void sapxep() {
        Collections.sort(list);
        Collections.reverse(list);
        xuat();
    }

    static void xoa() {
        System.out.println("Nhập họ tên cần xoá:");
        String ten = sc.nextLine();
        boolean daXoa = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(1).equalsIgnoreCase(ten)) {
                list.remove(i);
                daXoa = true;
                break;
            }
        }
        System.out.println(daXoa ? " Đã xoá ." : " Không tìm thấy.");
    }
}