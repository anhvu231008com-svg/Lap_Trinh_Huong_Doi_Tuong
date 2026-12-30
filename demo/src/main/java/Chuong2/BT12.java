package Chuong2;
import java.util.Scanner;
public class BT12 {
    private double chieuDai= 1.0;
    private double chieuRong = 1.0;
    public BT12(){

    }
    public BT12(double dai, double rong){
        setChieuDai(dai);
        setChieuRong(rong);
    }
    public double getChiueDai(){return chieuDai;}
    public double getChiueRROng(){return chieuRong;}

    public void setChieuDai(double dai){
        if(dai>0)chieuDai = dai;
    }
    public void setChieuRong(double rong){
        if(rong>0) chieuRong = rong;
    }
    public double tinhChuVi(){
        return(chieuDai + chieuRong)*2;
    }
    public double tinhDienTich(){
        return chieuDai + chieuRong;

    }
    public boolean kiemTraHinhVuong(){
        return chieuDai == chieuRong;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Chiều dài:");
        double d = Double.parseDouble(sc.nextLine());
        System.out.println("Chiều rộng:");
        double r = Double.parseDouble(sc.nextLine());
        BT12 h = new BT12(d,r);
        System.out.println("Chu vi: " +h.tinhChuVi());
        System.out.println("Diện tích:" +h.tinhDienTich());
        System.out.println("là hình vuông:" +h.kiemTraHinhVuong());
    }

}
