package Chuong2;

import java.util.Scanner;

public class BT4 {
    String ten ;
    double diemToan;
    double diemHoa;

    public BT4(String ten,double diemHoa, double diemToan){
        this.ten= ten;
        this.diemToan = diemToan;
        this.diemHoa= diemHoa;

    }
    public double diemTrungBinh(){
        return (diemToan + diemHoa) / 2;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên:");
        String ten = sc.nextLine();
        System.err.println("Nhập điểm toán:");
        double diemToan = sc.nextDouble();
        System.out.println("Nhập điểm hoá:");
        double diemHoa = sc.nextDouble();

        BT4 HS = new BT4(ten, diemHoa, diemToan);
        System.out.println("Sinh viên: " + ten);
        System.out.println("Điểm trung bình "+ HS.diemTrungBinh());
    }
}
