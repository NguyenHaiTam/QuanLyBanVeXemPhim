package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.DoanhThu;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;

public class Dao_HoaDon {
	private ArrayList<HoaDon> dshd;

	public Dao_HoaDon() {
		dshd = new ArrayList<HoaDon>();
	}

	public ArrayList<HoaDon> layDanhSachHoaDon() {
		try {
			ConnectDB.getInstance().connect();
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "select * from HoaDon";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dshd.add(hd);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dshd;
	}

	public boolean themHoaDon(HoaDon hd) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("insert into" + " HoaDon values(?, ?, ?, ?, ?, ?)");
			stmt.setString(1, hd.getMaHoaDon());
			stmt.setDate(2, Date.valueOf(hd.getNgayLap()));
			stmt.setString(3, hd.getNhanVien().getHoTen());
			stmt.setString(4, hd.getNhanVien().getMaNhanVien());
			stmt.setString(5, hd.getKhachHang().getMaKhachHang());
			stmt.setDouble(6, hd.getTongTien());
			n = stmt.executeUpdate();
			dshd.add(hd);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean capNhatHoaDon(HoaDon hd) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement(
					"update HoaDon set ngayLapHD=?, tongTien=?, maNhanVien=?, maKhachHang=?, tenNhanVien=? where maHoaDon=?");
			stmt.setDate(1, Date.valueOf(hd.getNgayLap()));
			stmt.setDouble(2, hd.getTongTien());
			stmt.setString(3, hd.getNhanVien().getMaNhanVien());
			stmt.setString(4, hd.getKhachHang().getMaKhachHang());
			stmt.setString(5, hd.getMaHoaDon());
			n = stmt.executeUpdate();
			dshd.set(dshd.indexOf(hd), hd);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public boolean xoaHoaDon(String maHoaDon) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("delete from HoaDon where maHoaDon = ?");
			stmt.setString(1, maHoaDon);
			n = stmt.executeUpdate();
			dshd.removeIf(ph -> ph.getMaHoaDon().equals(maHoaDon));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

	public ArrayList<HoaDon> timHoaDonTheoMaHD(String maHoaDon) {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement("Select * from HoaDon where maHoaDon=?");
			stmt.setString(1, maHoaDon);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}

	public ArrayList<HoaDon> timHoaDonTheoTenNV(String tenNhanVien) {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement("Select * from HoaDon where tenNhanVien=?");
			stmt.setDate(1, Date.valueOf(tenNhanVien));
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}

	public ArrayList<HoaDon> sapXepTheoMa() {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "Select * from HoaDon order by maHoaDon";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}

	public ArrayList<HoaDon> sapXepTheoTen() {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "Select * from HoaDon order by TenNhanVien";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
				;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}

	public ArrayList<HoaDon> sapXepTheoTien() {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "Select * from HoaDon order by tongTien";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
				;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}
	
	public ArrayList<HoaDon> timHoaDonTheoNamLap(String nam) {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement("Select * from HoaDon where YEAR(NgayLapHoaDon)=?");
			stmt.setString(1, nam);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}
	
	public ArrayList<HoaDon> timHoaDonTheoNamLap(String nam, String thang) {
		Dao_HoaDon dao = new Dao_HoaDon();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement("Select * from HoaDon where YEAR(NgayLapHoaDon)=? and MONTH(NgayLapHoaDon)=?");
			stmt.setString(1, nam);
			stmt.setString(2, thang);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maHD = rs.getString(1);
				LocalDate ngayLap = rs.getDate(2).toLocalDate();
				NhanVien nhanVien = new NhanVien(rs.getString(4), rs.getString(3));
				KhachHang khachHang = new KhachHang(rs.getString(5));
				double tongTien = rs.getDouble(6);
				HoaDon hd = new HoaDon(maHD, ngayLap, tongTien, nhanVien, khachHang);
				dao.dshd.add(hd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dshd;
	}

}
