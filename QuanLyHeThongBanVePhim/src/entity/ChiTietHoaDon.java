package entity;

public class ChiTietHoaDon {
	private HoaDon hoaDon;
	private SanPham sanPham;
	private int soLuongSanPham;
	private double thanhTien;

	public ChiTietHoaDon() {
		this.hoaDon = new HoaDon();
		this.sanPham = new SanPham();
		this.soLuongSanPham = 0;
		this.thanhTien = 0;
	}

	public ChiTietHoaDon(HoaDon hoaDon, SanPham sanPham, int soLuongSanPham, double thanhTien) {
		this.hoaDon = hoaDon;
		this.sanPham = sanPham;
		this.soLuongSanPham = soLuongSanPham;
		this.thanhTien = thanhTien;
	}

	public HoaDon getHoaDon() {
		return hoaDon;
	}

	public SanPham getSanPham() {
		return sanPham;
	}

	public int getSoLuongSanPham() {
		return soLuongSanPham;
	}

	public double getThanhTien() {
		return thanhTien;
	}

	public void setHoaDon(HoaDon hoaDon) {
		this.hoaDon = hoaDon;
	}

	public void setSanPham(SanPham sanPham) {
		this.sanPham = sanPham;
	}

	public void setSoLuongSanPham(int soLuongSanPham) {
		this.soLuongSanPham = soLuongSanPham;
	}

	public void setThanhTien(double thanhTien) {
		this.thanhTien = thanhTien;
	}

}
