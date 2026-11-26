package BBTTuan9;


import java.util.Scanner;
import java.util.ArrayList;

public class BTTuan9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SACHGIAOKHOA> dsgk = new ArrayList<>();
        ArrayList<SACHTHAMKHAO> dstk = new ArrayList<>();

        System.out.print("Nhap so luong sach giao khoa: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            SACHGIAOKHOA sgk = new SACHGIAOKHOA(sc);
            sgk.nhap();
            dsgk.add(sgk);
        }

        System.out.println("Nhap so luong sach tham khao: ");
        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            SACHTHAMKHAO sach = new SACHTHAMKHAO(sc);
            sach.nhap();
            dstk.add(sach);
        }

        System.out.println("DANH SACH SACH GIAO KHOA");
        for (int i = 0; i < dsgk.size(); i++) {
            dsgk.get(i).Insachgiaokhoa();
        }

        System.out.println("DANH SACH SACH THAM KHAO");
        for (int i = 0; i < dstk.size(); i++) {
            dstk.get(i).Insachgiaokhoa();
        }

        double tongsgk = 0;

        for (int i = 0; i < dsgk.size(); i++) {
            tongsgk = tongsgk + dsgk.get(i).Thanhtien();
        }

        double tongstk = 0;
        double tongDonGia = 0;

        for (int i = 0; i < dstk.size(); i++) {
            tongstk = tongstk + dstk.get(i).Thanhtien();
            tongDonGia = tongDonGia + dstk.get(i).donGia;
        }

        System.out.println("Tong thanh tien sach giao khoa: " + tongsgk);
        System.out.println("Tong thanh tien sach tham khao: " + tongstk);

        if (m > 0)
            System.out.println("Trung binh cong don gia sach tham khao: " + tongDonGia / m);
        else
            System.out.println("Khong co sach tham khao");

        System.out.println("Nhap nha xuat ban can tim: ");
        String x = sc.nextLine();
        System.out.println("Sach giao khoa cua nha xuat ban " + x);
        for (int i = 0; i < dsgk.size(); i++) {
            if (dsgk.get(i).nhaXuatBan.equalsIgnoreCase(x)) {
                System.out.println("Tim thay sach");
                dsgk.get(i).Insachgiaokhoa();
            }
        }
    }
}
