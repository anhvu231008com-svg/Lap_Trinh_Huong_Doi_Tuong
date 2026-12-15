package Chuong2;

public class SinhVien {
    int maSV;
    String hoTen;
    public SinhVien(int p1, String p2){
        maSV = p1;
        hoTen = p2;
        
    }
    void hienthi (){
        System.out.println("Ma SV: " + maSV);
        System.out.println("Ho Ten: " + hoTen);
    }


    public static void main(String[] args){
        SinhVien B1 = new SinhVien(51423333, "Vu");
        B1.maSV = 1;
        B1.hoTen = "Anh Vu";
        B1.hienthi();
    }

}