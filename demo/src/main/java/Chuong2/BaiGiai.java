package Chuong2;

public class BaiGiai {
    //B1 khai báo thuộc tính 
    String hoTen;
    int maSV;
    //B2 Khai báo hàm khởi tạo Constructor
    public BaiGiai(){
        hoTen="Anh Vu";
        maSV= 1;
    }
    public BaiGiai(String hoten,int masv){//Constructor có tham số
        hoTen=hoten;
        maSV=masv;

    }
    //Hàm hiển thị 
    void hienthi(){
        System.out.println("Họ tên là; " + hoTen  +"Ma sinh vien la: " + maSV);
    }
    public static void main(String[] args) {
        //Tạo đối tượng
        BaiGiai B1 = new BaiGiai();
        B1.hienthi();
        //Tạo đối tượng B2
        BaiGiai B2 = new BaiGiai();
        B2.hienthi();
    }
}
