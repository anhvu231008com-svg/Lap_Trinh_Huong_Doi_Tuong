package Chuong2;
import java.util.Scanner; 
public class BT11 {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public BT11(String ma, String ten, double gia, int soLuong){
        maSanPham = ma;
        tenSanPham = ten;
        setDonGia(gia);
        setSoLuongTonKho(soLuong);
    }
    public String getMaSanPham(){ return maSanPham;}
    public void setMaSanPham(String ma){ maSanPham = ma;}
    public String getTenSanPham(){ return tenSanPham;}
    public void setTenSanPham(String ten){ tenSanPham = ten;}
    public double getDonGia(){ return donGia;}
    public int getSoLuongTonKho(){ return soLuongTonKho;}

    public void setDonGia(double gia){
        if(gia>0){
            donGia =gia;

        }else {
            System.out.println("Lỗi : đơn giá phải lớn hơn 0! ");
        }
    }

    public void setSoLuongTonKho(int soLuong){
        if(soLuong>=0){
            soLuongTonKho = soLuong;
        }else{
            System.out.println("Lỗi: Số lượng không được âm");
        }
    }
    public double tinhTongGiaTriTonKho(){
        return donGia* soLuongTonKho;
    }
    public void banHang(int soLuongBan){
        if(soLuongBan <=0){
            System.out.println("Số lượng bán phải lớn hơn 0!");
        }else if (soLuongBan <= soLuongTonKho){
            soLuongTonKho -= soLuongBan;
            System.out.println("Bán thành công");
        }else{
            System.out.println("Hết hàng(không đủ số lượng)!");
        }
    }
    public void hienthi(){
        System.out.println(maSanPham + "-" + tenSanPham);
        System.out.println("Đơn giá :     " + donGia);
        System.out.println("Tồn kho     " + soLuongTonKho);
        System.out.println("Tổng giá trị:          " + tinhTongGiaTriTonKho());
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        BT11 sp = new BT11("SP01","bàn phím", 300000,10);
        sp.hienthi();
        System.out.println("Nhập số lượng bán:");
        sp.banHang(Integer.parseInt(sc.nextLine()));
        sp.hienthi();
    }
    
}
