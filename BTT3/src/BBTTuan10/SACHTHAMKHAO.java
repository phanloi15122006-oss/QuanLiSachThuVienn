package BBTTuan10;

public class SACHTHAMKHAO extends SACH{
    private double Thue;

    @Override
    public double tinhThanhTien(){
        return soLuong * donGia + Thue;
    }

    public SACHTHAMKHAO(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double Thue){
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.Thue = Thue;
    }

    @Override
    public String toString(){
        return super.toString() +", Thue: "  +Thue;
    }
}
