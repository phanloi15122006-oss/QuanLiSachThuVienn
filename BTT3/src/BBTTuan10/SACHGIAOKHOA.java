package BBTTuan10;

public class SACHGIAOKHOA extends SACH{
    private String tinhTrang;

    @Override
    public double tinhThanhTien(){
        if(tinhTrang.equalsIgnoreCase("Moi"))
            return soLuong*donGia;
        else
            return soLuong*donGia*0.5;
    }

    public SACHGIAOKHOA(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang){
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public String toString(){
        return super.toString() + ", Tinh trang: " +tinhTrang;
    }
}
