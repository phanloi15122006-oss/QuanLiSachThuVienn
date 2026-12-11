package BBTTuan10;

public abstract class SACH implements IThanhtien{
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public SACH(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan){
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public abstract double tinhThanhTien();

    @Override
    public String toString(){
        return super.toString() + "Ma sach: " + maSach + ", Ngay nhap: " + ngayNhap + ", Don gia: " + donGia + ", So luong: " + soLuong + ", Nha xuat ban: " + nhaXuatBan;
    }
}
