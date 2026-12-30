package Chuong2;
import java.util.Scanner;
public class BT13 {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public BT13(String ma,String ten , double luong , int ngay){
        maNhanVien = ma;
        hoTen = ten;
        setLuongCoBan(luong);
        setSoNgayCong(ngay);
    }

    public String getMaNhanVien(){return maNhanVien;}
    public void setMaNhanVien(String ma){ maNhanVien = ma;}
    public String getHoTen(){return hoTen;}
    public void setHoTen(String ten){hoTen = ten;}
    public double getLuongCoBan(){return luongCoBan;}
    public int getSongayCong(){return soNgayCong;}

    public void setLuongCoBan(double luong){
        if(luong>0){
            luongCoBan =luong;

        }else{
            System.out.println("Lỗi:Luong phải lớn hơn 0!");
        }
    }
    public void setSoNgayCong(int ngay){
        if(ngay >=0 && ngay<=31){
            soNgayCong = ngay;
        }else{
            System.out.println("Lỗi : ngyaf công phải từ 0 đến 31!");
        }
    }

    public double tinhLuongThucLinh(){
        return luongCoBan * soNgayCong/26;
       
    }
    public void hienthi(){
         System.out.println("Mã NV: " + maNhanVien );
        System.out.println("Họ tên:" + hoTen);
        System.out.println("Lương cơ bản:" + luongCoBan);
        System.out.println("Ngày công:" + soNgayCong);
        System.out.println("Thực lĩnh:" + tinhLuongThucLinh());
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Mã NV:");
        String ma = sc.nextLine();
        System.out.println("Họ tên:");
        String ten = sc.nextLine();
        System.out.println("Luong cơ bản");
        double luong = Double.parseDouble(sc.nextLine());
        System.out.println("Số ngày công:");
        int ngay = Integer.parseInt(sc.nextLine());
        BT13 nv = new BT13(ma , ten, luong, ngay);
        nv.hienthi();
    }
}
