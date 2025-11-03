package entity;

import java.util.Objects;

public class SanPham {
	private String maSanPham, tenSanPham;
	double donGia;

	public SanPham() {
		this.maSanPham = "";
		this.tenSanPham = "";
		this.donGia = 0;
	}

	public SanPham(String maSanPham) {
		this.maSanPham = maSanPham;
		this.tenSanPham = "";
		this.donGia = 0;
	}

	public SanPham(String maSanPham, String tenSanPham, double donGia) {
		this.maSanPham = maSanPham;
		this.tenSanPham = tenSanPham;
		this.donGia = donGia;
	}

	public String getMaSanPham() {
		return maSanPham;
	}

	public String getTenSanPham() {
		return tenSanPham;
	}

	public double getDonGia() {
		return donGia;
	}

	public void setMaSanPham(String maSanPham) {
		this.maSanPham = maSanPham;
	}

	public void setTenSanPham(String tenSanPham) {
		this.tenSanPham = tenSanPham;
	}

	public void setDonGia(double donGia) {
		this.donGia = donGia;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maSanPham);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SanPham other = (SanPham) obj;
		return Objects.equals(maSanPham, other.maSanPham);
	}

}
