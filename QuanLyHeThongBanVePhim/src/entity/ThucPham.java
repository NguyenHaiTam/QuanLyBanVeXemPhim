package entity;

import java.time.LocalDate;
import java.util.Objects;

public class ThucPham {
	private String maThucPham;
	private String tenThucPham;
	private LocalDate ngaySanXuat;
	private LocalDate hanSuDung;
	private int soLuongTonKho;
	private double donGia;
	private String nhaCungCap;
	private boolean loai;

	public ThucPham(String maThucPham, String tenThucPham, LocalDate ngaySanXuat, LocalDate hanSuDung,
			int soLuongTonKho, double donGia, String nhaCungCap, boolean loai) { // Cập nhật tham số
		this.maThucPham = maThucPham;
		this.tenThucPham = tenThucPham;
		this.ngaySanXuat = ngaySanXuat;
		this.hanSuDung = hanSuDung;
		this.soLuongTonKho = soLuongTonKho; // Cập nhật gán
		this.donGia = donGia;
		this.nhaCungCap = nhaCungCap;
		this.loai = loai;
	}

	public ThucPham(String maThucPham) {
		this.maThucPham = maThucPham;
		this.tenThucPham = "";
		this.ngaySanXuat = LocalDate.now();
		this.hanSuDung = LocalDate.now();
		this.soLuongTonKho = 0; // Đặt mặc định là 0
		this.donGia = 0;
		this.nhaCungCap = "";
		this.loai = false;
	}

	public String getMaThucPham() {
		return maThucPham;
	}
	public void setMaThucPham(String maThucPham) {
		this.maThucPham = maThucPham;
	}
	public String getTenThucPham() {
		return tenThucPham;
	}
	public void setTenThucPham(String tenThucPham) {
		this.tenThucPham = tenThucPham;
	}
	public LocalDate getNgaySanXuat() {
		return ngaySanXuat;
	}
	public void setNgaySanXuat(LocalDate ngaySanXuat) {
		this.ngaySanXuat = ngaySanXuat;
	}
	public LocalDate getHanSuDung() {
		return hanSuDung;
	}
	public void setHanSuDung(LocalDate hanSuDung) {
		this.hanSuDung = hanSuDung;
	}
	
	public int getSoLuongTonKho() { // Cập nhật phương thức getter
		return soLuongTonKho;
	}
	public void setSoLuongTonKho(int soLuongTonKho) { // Cập nhật phương thức setter
		this.soLuongTonKho = soLuongTonKho;
	}

	public double getDonGia() {
		return donGia;
	}
	public void setDonGia(double donGia) {
		this.donGia = donGia;
	}
	public String getNhaCungCap() {
		return nhaCungCap;
	}
	public void setNhaCungCap(String nhaCungCap) {
		this.nhaCungCap = nhaCungCap;
	}
	public boolean isLoai() {
		return loai;
	}
	public void setLoai(boolean loai) {
		this.loai = loai;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maThucPham);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ThucPham other = (ThucPham) obj;
		return Objects.equals(maThucPham, other.maThucPham);
	}
}