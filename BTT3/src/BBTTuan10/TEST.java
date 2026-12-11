package BBTTuan10;

import java.util.ArrayList;

public class TEST {
    public static void main(String[] args){
        SACHGIAOKHOA sgk = new SACHGIAOKHOA("001", "22/7/2026", 2000, 10,"Kim Đồng",  "Moi");
        SACHGIAOKHOA sgk1 = new SACHGIAOKHOA("002", "23/7/2026", 5000, 10, "Lao Động", "Cu");
        SACHTHAMKHAO stk = new SACHTHAMKHAO("003", "24/7/2026", 10000, 10, "Tổng hợp", 2000);
        SACHTHAMKHAO stk1 = new SACHTHAMKHAO("004","25/7/2026", 30000, 10, "Lao Động", 5000);

        ArrayList<SACH> dss = new ArrayList<>();

        dss.add(sgk);
        dss.add(sgk1);
        dss.add(stk);
        dss.add(stk1);

        double tongtien = 0;
        for(SACH S : dss)
        {
            double ThanhTien= S.tinhThanhTien();
            tongtien +=ThanhTien;
        }

        System.out.println(dss.toString());
        System.out.println("Tong tien : " +tongtien);

    }
}
