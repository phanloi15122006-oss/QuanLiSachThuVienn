package BBTTuan9;

import java.util.Scanner;

public class SACHTHAMKHAO extends SACH{
    private double Thue;

    public double Thanhtien(){
        return soLuong*donGia + Thue;
    }

    public SACHTHAMKHAO(Scanner sc) {
        super(sc);
    }

    public void nhap() {
        super.nhap();
        System.out.print("Nhap thue: ");
        Thue = sc.nextDouble();
        sc.nextLine();
    }

    public void Insachgiaokhoa(){
        super.Insachgiaokhoa();
        System.out.println("Thue: " + Thue);
        System.out.println("Thanh tien: " + Thanhtien());
    }
}
