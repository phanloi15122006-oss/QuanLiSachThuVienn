package BBTTuan9;

import java.util.Scanner;

public class SACHGIAOKHOA extends SACH{
    private String tinhTrang;

    public double Thanhtien(){
        if(tinhTrang.equalsIgnoreCase("Moi"))
            return soLuong*donGia;
        else
            return soLuong*donGia*0.5;
    }

    public SACHGIAOKHOA(Scanner sc) {
        super(sc);
    }

    public void nhap() {
        super.nhap();
        System.out.print("Nhap tinh trang sach: ");
        tinhTrang = sc.nextLine();
    }

    public void Insachgiaokhoa(){
        super.Insachgiaokhoa();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + Thanhtien());
    }
}
