package Chuong2;

import java.util.Scanner;

public class BT10 {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public BT10() {

    }

    public BT10(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);

    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;

    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Lỗi : tuổi phải từ 18 đến 100");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Lỗi: Điểm trung bình phải từ  0.0 đến 10.0!");

        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) {
            return "Giỏi ";

        } else if (diemTrungBinh >= 6.5) {
            return "Khá";
        } else if (diemTrungBinh >= 5.0) {
            return "Trung Bình ";
        }
        return "Yếu";
    }

    public void hienThiThongTin() {
        System.out.println("Mã Sinh Viên :" + maSinhVien);
        System.out.println("Họ tên :" + hoTen);
        System.out.println("Tuổi:" + tuoi);
        System.out.println("Điểm trung bình:" + diemTrungBinh);
        System.out.println("Xếp loại :" + xepLoaiHocLuc());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BT10 sv1 = new BT10("SV01", "Nguyễn Văn A", 19, 8.5);
        BT10 sv2 = new BT10();

        System.out.print("Mã sinh viên: ");
        sv2.setMaSinhVien(sc.nextLine());
        System.out.print("Họ tên: ");
        sv2.setHoTen(sc.nextLine());
        System.out.print("Tuổi: ");
        sv2.setTuoi(Integer.parseInt(sc.nextLine()));
        System.out.print("Điểm trung bình: ");
        sv2.setDiemTrungBinh(Double.parseDouble(sc.nextLine()));

        System.out.println("--- Sinh viên 1 ---");
        sv1.hienThiThongTin();
        System.out.println("--- Sinh viên 2 ---");
        sv2.hienThiThongTin();
    }
}
