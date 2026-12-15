package Chuong2;

public class Bai1 {
    //Khai bao thuoc tinh
    String hoten="Anh Vu";
    //Phuong thuc khoi tao ko co tham so 
    public Bai1(){
        System.out.println("Anh Vu");
    }
    //Phuong thuc hien thi ho ten 
    void hienthi(){
       System.out.println("Anh Vu");
    }

    public static void main(String[] args) {
        //Tao doi tuong B1
        Bai1 B1 = new Bai1();
        System.out.println(B1.hoten);
        B1.hienthi();
    }
}
