package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.table.DefaultTableModel;

import dao.Dao_HoaDon;
import dao.Dao_Phim;
import entity.HoaDon;
import entity.Phim;

public class Gui_QuanLyHoaDon extends JFrame implements ActionListener, MenuListener {
	private JMenu quanLyMenu;
	private JMenu banHangMenu;
	private JMenu thongKeMenu;
	private JMenu dangXuatMenu;
	private JToolBar toolBar = new JToolBar();
	private JButton btnPhim;
	private JButton btnSuatChieu;
	private JButton btnKhachHang;
	private JButton btnNhanVien;
	private JButton btnHoaDon;
	private JButton btnVe;
	private JButton btnThucPham;
	private JRadioButton radMa;
	private JTextField txtTimMa;
	private JButton btnTim;
	private DefaultTableModel tableModel;
	private JTable table;
	private Container bCenter;
	private JButton btnXoa;
	private JButton btnXemChiTiet;
	private JRadioButton radSapXepNgayLap;
	private JRadioButton radSapXepTien;
	private JButton btnSapXep;
	private JLabel lblTimTheoTenNV;
	private JTextField txtTimTenNV;
	private JButton btnTimKiemTenNV;
	private JLabel lblTimTheoMaHD;
	private JTextField txtTimTheoMaHD;
	private JButton btnTimKiemTheoMaHD;
	private JRadioButton radSapXepTen;
	private Object String;
	private java.lang.String maHoaDon;
	private JButton btnTaiKhoan;
	private Dao_HoaDon dshd = new Dao_HoaDon();
	private JButton btnDoanhThu;

	public Gui_QuanLyHoaDon() {
		setTitle("Quản lý hóa đơn");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(104, 109, 224));

		// Thêm các JMenu
		quanLyMenu = new JMenu("Quản lý");
		banHangMenu = new JMenu("Bán hàng");
		thongKeMenu = new JMenu("Thống kê");
		dangXuatMenu = new JMenu("Đăng xuất");

		quanLyMenu.setPreferredSize(new Dimension(150, 40));
		quanLyMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		quanLyMenu.setBackground(Color.white);
		quanLyMenu.setForeground(Color.black);
		quanLyMenu.setOpaque(true);

//		banHangMenu.setPreferredSize(new Dimension(150, 40));
//		banHangMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
//		banHangMenu.setForeground(Color.white);

		thongKeMenu.setPreferredSize(new Dimension(150, 40));
		thongKeMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		thongKeMenu.setForeground(Color.white);

		dangXuatMenu.setPreferredSize(new Dimension(150, 40));
		dangXuatMenu.setBorder(new EmptyBorder(0, 25, 0, 50));
		dangXuatMenu.setForeground(Color.white);
		dangXuatMenu.setIcon(resizeImage("image//dangXuat-icon.jpg", 40, 40));

		menuBar.add(quanLyMenu);
//		menuBar.add(banHangMenu);
		menuBar.add(thongKeMenu);
		menuBar.add(Box.createHorizontalGlue());
		menuBar.add(dangXuatMenu);

		setJMenuBar(menuBar);

		// Tạo JPanel cố định cho các nút điều khiển

		// Thêm các nút điều khiển
		toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnSuatChieu = createControlButton("Suất chiếu", "image//suatChieu-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnThucPham = createControlButton("Thực phẩm", "image//bap-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnNhanVien = createControlButton("Nhân viên", "image//employee-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnHoaDon = createControlButton("Hóa đơn", "image//hoaDon-icon.png", 40, 40));
		btnHoaDon.setBackground(new Color(104, 109, 224));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnVe = createControlButton("Vé", "image//ticket-icon.png", 40, 40));

		// Đặt controlPanel ở phía trên cùng (giống như thanh công cụ cố định)
		add(toolBar, BorderLayout.NORTH);

		// Thêm logo Cineplex
		JPanel jpWest = new JPanel();
		Box bWest = Box.createVerticalBox();
		Box bWest1, bWest2, bWest3, bWest4, bWest5, bWest6, bWest7, bWest8;
		bWest.setBackground(Color.lightGray);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest1 = Box.createHorizontalBox());
		JLabel lblTitle;
		bWest1.add(lblTitle = new JLabel("Tra cứu hóa đơn"));
		lblTitle.setForeground(new Color(104, 109, 224));
		lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest2 = Box.createHorizontalBox());
		bWest2.add(lblTimTheoTenNV = new JLabel("Tìm kiếm theo tên nhân viên: "));
		bWest2.add(txtTimTenNV = new JTextField());
		bWest2.add(btnTimKiemTenNV = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest3 = Box.createHorizontalBox());
		bWest3.add(lblTimTheoMaHD = new JLabel("Tìm kiếm theo mã hóa đơn:    "));
		bWest3.add(txtTimTheoMaHD = new JTextField());
		bWest3.add(btnTimKiemTheoMaHD = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest4 = Box.createHorizontalBox());
		JLabel lblSapXep;
		bWest4.add(lblSapXep = new JLabel("Sắp xếp hóa đơn theo tiêu chí"));
		lblSapXep.setForeground(new Color(104, 109, 224));
		lblSapXep.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest5 = Box.createHorizontalBox());
		bWest5.add(radSapXepNgayLap = new JRadioButton("Sắp xếp theo ngày lập hóa đơn"));
		bWest5.add(Box.createHorizontalStrut(90));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest6 = Box.createHorizontalBox());
		bWest6.add(radSapXepTien = new JRadioButton("Sắp xếp theo tổng tiền"));
		bWest6.add(Box.createHorizontalStrut(135));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest7 = Box.createHorizontalBox());
		bWest7.add(radSapXepTen = new JRadioButton("Sắp xếp theo tên nhân viên"));
		bWest7.add(Box.createHorizontalStrut(110));
		ButtonGroup groupSapXep = new ButtonGroup();
		groupSapXep.add(radSapXepNgayLap);
		groupSapXep.add(radSapXepTien);
		groupSapXep.add(radSapXepTen);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest8 = Box.createHorizontalBox());
		bWest8.add(btnSapXep = new JButton("Sắp xếp"));

		jpWest.add(bWest);
		jpWest.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(jpWest, BorderLayout.WEST);

		JPanel jpCenter = new JPanel();
		jpCenter.setBackground(Color.white);
		Box bCenter = Box.createVerticalBox();
		bCenter.setBackground(Color.blue);
		Box bCenter1, bCenter2;
		bCenter.add(Box.createVerticalStrut(30));

		String[] row = { "STT", "Mã hóa đơn", "Mã nhân viên", "Tên nhân viên", "Ngày lập hóa đơn", "Tổng tiền" };
		tableModel = new DefaultTableModel(row, 0);
		JScrollPane scroll = new JScrollPane();
		scroll.setViewportView(table = new JTable(tableModel));
		table.setAutoCreateRowSorter(true);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);
		table.setPreferredScrollableViewportSize(new Dimension(1050, 550));
		bCenter.add(bCenter1 = Box.createHorizontalBox());
		bCenter1.add(Box.createHorizontalStrut(30));
		bCenter1.add(scroll);
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter2 = Box.createHorizontalBox());
		bCenter2.add(btnXemChiTiet = new JButton("Xem chi tiết hóa đơn"));
		bCenter2.add(Box.createHorizontalStrut(20));
		bCenter2.add(btnXoa = new JButton("Xóa"));

		jpCenter.add(bCenter);
		add(jpCenter, BorderLayout.CENTER);

		btnPhim.addActionListener(this);
		btnSuatChieu.addActionListener(this);
		btnThucPham.addActionListener(this);
		btnKhachHang.addActionListener(this);
		btnNhanVien.addActionListener(this);
		btnHoaDon.addActionListener(this);
		btnVe.addActionListener(this);

		btnXemChiTiet.addActionListener(this);
		btnXoa.addActionListener(this);
//		btnTim.addActionListener(this);
		btnSapXep.addActionListener(this);

		quanLyMenu.addMenuListener(this);
		banHangMenu.addMenuListener(this);
		thongKeMenu.addMenuListener(this);
		dangXuatMenu.addMenuListener(this);
		
		DocDuLieuDatabaseVaoTable();
	}

	private static void chinhMauMenu(JMenu menu1, JMenu menu2) {
		menu2.setForeground(Color.white);
		menu2.setBackground(new Color(104, 109, 224));
		menu2.setOpaque(true);

		menu1.setBackground(Color.white);
		menu1.setForeground(Color.black);
		menu1.setOpaque(true);
	}

	private static JButton createControlButton(String text, String iconPath, int width, int height) {
		JButton button = new JButton(text);
		ImageIcon icon = new ImageIcon(iconPath);
		Image img = icon.getImage();
		Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		icon = new ImageIcon(scaledImg);
		button.setIcon(icon); // Đường dẫn tới file icon
		button.setFocusable(false);
		return button;
	}

	private static ImageIcon resizeImage(String iconPath, int width, int height) {
		ImageIcon icon = new ImageIcon(iconPath);
		Image img = icon.getImage();
		Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		icon = new ImageIcon(scaledImg);
		return icon;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnPhim)) {
			new Gui_QuanLyPhim().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnSuatChieu)) {
			new Gui_QuanLySuatChieu().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnThucPham)) {
			new Gui_QuanLyThucPham().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnKhachHang)) {
			new Gui_QuanLyKhachHang().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnNhanVien)) {
			new Gui_QuanLyNhanVien().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnHoaDon)) {
			new Gui_QuanLyHoaDon().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnVe)) {
			new Gui_QuanLyVe().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnXemChiTiet)) {
			maHoaDon = ""; // Bạn có thể lấy mã hóa đơn từ bảng nếu cần
			new Gui_InChiTietHoaDon(this, maHoaDon).setVisible(true);
		}
		if (o.equals(btnDoanhThu)) {
			new Gui_ThongKeDoanhThu().setVisible(true);
			this.setVisible(false);
		}
//		if (o.equals(btnSanPham)) {
//			new Gui_ThongKeSanPham().setVisible(true);
//			this.setVisible(false);
//		}
//		if (o.equals(btnKhachHang)) {
//			new Gui_ThongKeKhachHang().setVisible(true);
//			this.setVisible(false);
//		}
		if (o.equals(btnXoa))
			actionXoa();
		if (o.equals(btnTimKiemTenNV))
			actionTimTheoTenNV();
		if (o.equals(btnTimKiemTheoMaHD))
			actionTimTheoMaHD();
		if (o.equals(btnSapXep))
			actionSapXep();
	}

	private void actionSapXep() {
		// TODO Auto-generated method stub
		if (radSapXepNgayLap.isSelected()) {
			ArrayList<HoaDon> list = dshd.sapXepTheoTen();
			XoaDataTrenModel();
			int i = 0;
			for (HoaDon hoaDon : list) {
				tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
						hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
				i++;
			}
		}
		if (radSapXepTien.isSelected()) {
			ArrayList<HoaDon> list = dshd.sapXepTheoTien();
			XoaDataTrenModel();
			int i = 0;
			for (HoaDon hoaDon : list) {
				tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
						hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
				i++;
			}
		}
		if (radSapXepTen.isSelected()) {
			ArrayList<HoaDon> list = dshd.sapXepTheoTien();
			XoaDataTrenModel();
			int i = 0;
			for (HoaDon hoaDon : list) {
				tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
						hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
				i++;
			}
		}
	}

	private void actionTimTheoTenNV() {
		// TODO Auto-generated method stub
		String timTenNV = txtTimTenNV.getText().trim();
		ArrayList<HoaDon> list = dshd.timHoaDonTheoTenNV(timTenNV);
		if (timTenNV.isBlank()) {
			DocDuLieuDatabaseVaoTable();
		} else {
			if (list != null) {
				XoaDataTrenModel();
				int i = 0;
				for (HoaDon hoaDon : list) {
					tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
							hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
				}
			} else {
				JOptionPane.showMessageDialog(null, "Không tìm thấy.");
				txtTimTenNV.requestFocus();
				txtTimTenNV.selectAll();
			}
		}
	}

	private void actionTimTheoMaHD() {
		// TODO Auto-generated method stub
		String timMaHD = txtTimTheoMaHD.getText().trim();
		ArrayList<HoaDon> list = dshd.timHoaDonTheoTenNV(timMaHD);
		if (timMaHD.isBlank()) {
			DocDuLieuDatabaseVaoTable();
		} else {
			if (list != null) {
				XoaDataTrenModel();
				int i = 0;
				for (HoaDon hoaDon : list) {
					tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
							hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
					i++;
				}
			} else {
				JOptionPane.showMessageDialog(null, "Không tìm thấy.");
				txtTimTheoMaHD.requestFocus();
				txtTimTheoMaHD.selectAll();
			}
		}
	}

	private void actionXoa() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		if (row != -1) {
			String maHoaDon = (String) table.getModel().getValueAt(row, 1);
			int hoiNhac = JOptionPane.showConfirmDialog(this, "Bạn có thật sự muốn xóa? ", "Chú ý",
					JOptionPane.YES_NO_OPTION);
			if (hoiNhac == JOptionPane.YES_OPTION)
				if (dshd.xoaHoaDon(maHoaDon)) {
					tableModel.removeRow(row);
				}
		}
	}

	private void DocDuLieuDatabaseVaoTable() {
		Dao_HoaDon dshd = new Dao_HoaDon();
		ArrayList<HoaDon> list = dshd.layDanhSachHoaDon();
		int i = 0;
		for (HoaDon hoaDon : list) {
			tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
					hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
			i++;
		}
		table.setModel(tableModel);
	}

	public void XoaDataTrenModel() {
		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
		dtm.getDataVector().removeAllElements();
	}

	@Override
	public void menuSelected(MenuEvent e) {
		// TODO Auto-generated method stub
		JMenu sourceMenu = (JMenu) e.getSource();
		toolBar.removeAll();
		if (sourceMenu.getText().equals("Quản lý")) {
			chinhMauMenu(quanLyMenu, thongKeMenu);
			toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnSuatChieu = createControlButton("Suất chiếu", "image//suatChieu-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnThucPham = createControlButton("Thực phẩm", "image//bap-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnNhanVien = createControlButton("Nhân viên", "image//employee-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnHoaDon = createControlButton("Hóa đơn", "image//hoaDon-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnVe = createControlButton("Vé", "image//ticket-icon.png", 40, 40));

			toolBar.revalidate();
			toolBar.repaint();

			btnPhim.addActionListener(this);
			btnSuatChieu.addActionListener(this);
			btnThucPham.addActionListener(this);
			btnKhachHang.addActionListener(this);
			btnNhanVien.addActionListener(this);
			btnHoaDon.addActionListener(this);
			btnVe.addActionListener(this);
		}
		if (sourceMenu.getText().equals("Thống kê")) {
			chinhMauMenu(thongKeMenu, quanLyMenu);
			toolBar.add(btnDoanhThu = createControlButton("Doanh thu", "image//doanhthu-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(btnSanPham = createControlButton("Sản phẩm", "image//sanpham-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));

			toolBar.revalidate();
			toolBar.repaint();

			btnDoanhThu.addActionListener(this);
//			btnSanPham.addActionListener(this);
//			btnKhachHang.addActionListener(this);
		}
		if (sourceMenu.getText().equals("Đăng xuất")) {
			new Gui_DangNhap().setVisible(true);
			this.setVisible(false);
		}
	}

	@Override
	public void menuDeselected(MenuEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void menuCanceled(MenuEvent e) {
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		new Gui_QuanLyHoaDon().setVisible(true);
	}
}
