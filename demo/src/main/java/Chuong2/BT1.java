package Chuong2;

public class BT1 {
    //Khai báo thuộc tính (Attribute)
    int x;
    int y;
    //Contructor
    public BT1(){
        this.x = 0;
        this.y =0;

    }
    /*Khai báo và định nghĩa các phương thúc trong class */
    public void khoi_gan(int a,int b){
        this.x=a;
        this.y=b;

    }
    public void di_chuyen(int dx , int dy){
        this.x +=dx;
        this.y +=dy;

    
    }
    void hien_thi(){
        System.out.println("Toa do:");
        System.out.println("(x,y)=("+x+"."+y+")\n");
    }
    //Hàm Main
    public static void main(String[] args){
        BT1 p1 = new BT1();//Khai báo đối tượng p1 thuộc lớp BT
        //Thao tác với đối tượng p1
        p1.hien_thi();
        //Khởi gán giá trị cho p1
        p1.khoi_gan(3, 05);
        p1.hien_thi();
        //di chuyển p1
        p1.di_chuyen(2, 05);
        p1.hien_thi();
        System.out.println("\n");
    }
}
