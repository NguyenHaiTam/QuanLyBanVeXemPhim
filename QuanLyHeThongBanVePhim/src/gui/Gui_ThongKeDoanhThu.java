package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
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
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import dao.Dao_DoanhThu;
import dao.Dao_HoaDon;
import entity.DoanhThu;
import entity.HoaDon;

public class Gui_ThongKeDoanhThu extends JFrame implements ActionListener, MenuListener {
	private JButton btnDoanhThu;
	private JToolBar toolBar = new JToolBar();
	private JButton btnSanPham;
	private JButton btnThucPham;
	private JButton btnSuatChieu;
	private JMenu quanLyMenu;
	private JMenu banHangMenu;
	private JMenu thongKeMenu;
	private JMenu dangXuatMenu;
	private JButton btnKhachHang;
	private JButton btnNhanVien;
	private JButton btnHoaDon;
	private JButton btnVe;
	private AbstractButton btnTaiKhoan;
	private JButton btnPhim;
	private JCheckBox checkBoxNam;
	private JCheckBox checkBoxThang;
	private JButton btnThongKe;
	private DefaultTableModel tableModel;
	private JTable table;
	private JComboBox<String> cbNam;
	private JComboBox<String> cbThang;
	private JLabel lblTongDoanhThu;
	private JLabel lblTong;

	private TreeMap<Integer, Double> doanhThu = new TreeMap<>();
	private JLabel lblHoaDon;
	private JLabel lblBieuDo;

	private Dao_DoanhThu dsdt = new Dao_DoanhThu();
	private Dao_HoaDon dshd = new Dao_HoaDon();
	private Box bWest7;
	private JPanel jpCenter;
	private JPanel chartPanel;

	public Gui_ThongKeDoanhThu() {
		setTitle("Thống kê doanh thu");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(104, 109, 224));

		// Thêm các JMenu
		quanLyMenu = new JMenu("Quản lý");
		thongKeMenu = new JMenu("Thống kê");
		dangXuatMenu = new JMenu("Đăng xuất");

		quanLyMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		quanLyMenu.setForeground(Color.white);

		thongKeMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		thongKeMenu.setBackground(Color.white);
		thongKeMenu.setForeground(Color.black);
		thongKeMenu.setOpaque(true);

		dangXuatMenu.setBorder(new EmptyBorder(0, 25, 0, 50));
		dangXuatMenu.setForeground(Color.white);
		dangXuatMenu.setIcon(resizeImage("image//dangXuat-icon.jpg", 40, 40));

		menuBar.add(quanLyMenu);
		menuBar.add(thongKeMenu);
		menuBar.add(Box.createHorizontalGlue());
		menuBar.add(dangXuatMenu);

		setJMenuBar(menuBar);

		// Thêm các nút điều khiển
		toolBar.add(btnDoanhThu = createControlButton("Doanh thu", "image//doanhthu-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		btnDoanhThu.setBackground(new Color(104, 109, 224));
//		toolBar.add(btnSanPham = createControlButton("Sản phẩm", "image//sanpham-icon.png", 40, 40));
//		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//		toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
//		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));

		// Đặt controlPanel ở phía trên cùng (giống như thanh công cụ cố định)
		add(toolBar, BorderLayout.NORTH);

		// Thêm logo Cineplex
		JPanel jpWest = new JPanel();
		Box bWest = Box.createVerticalBox();
		Box bWest1, bWest2, bWest3, bWest4, bWest5, bWest6;
		bWest.setBackground(Color.lightGray);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest1 = Box.createHorizontalBox());
		JLabel lblTitle;
		bWest1.add(lblTitle = new JLabel("Thống kế doanh thu"));
		lblTitle.setForeground(new Color(104, 109, 224));
		lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest2 = Box.createHorizontalBox());
		bWest2.add(checkBoxNam = new JCheckBox("Thống kê doanh thu theo năm"));
		bWest2.add(Box.createHorizontalStrut(115));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest3 = Box.createHorizontalBox());
		bWest3.add(cbNam = new JComboBox<String>());
		cbNam.addItem("Tất cả");
		cbNam.addItem("Năm 2024");
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest4 = Box.createHorizontalBox());
		bWest4.add(checkBoxThang = new JCheckBox("Thống kê doanh thu theo tháng"));
		bWest4.add(Box.createHorizontalStrut(110));
		bWest.add(Box.createVerticalStrut(10));
		checkBoxThang.setEnabled(false);

		bWest.add(bWest5 = Box.createHorizontalBox());
		bWest5.add(cbThang = new JComboBox<String>());
		for (int i = 1; i < 13; i++) {
			cbThang.addItem("Tháng " + i);
		}
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest6 = Box.createHorizontalBox());
		bWest6.add(btnThongKe = new JButton("Thống kê"));
		bWest.add(Box.createVerticalStrut(40));

		bWest.add(bWest7 = Box.createHorizontalBox());
		bWest7.add(lblTongDoanhThu = new JLabel("Tổng doanh thu: "));
		bWest7.add(lblTong = tongDoanhThu(dsdt.layDoanhThuTatCa()));
		lblTongDoanhThu.setFont(new Font("Arial", Font.BOLD, 20));
		lblTong.setForeground(Color.red);
		lblTong.setFont(new Font("Arial", Font.BOLD, 20));

		jpWest.add(bWest);
		jpWest.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(jpWest, BorderLayout.WEST);

		jpCenter = new JPanel();
		jpCenter.setBackground(Color.white);
		Box bCenter = Box.createVerticalBox();
		bCenter.setBackground(Color.blue);
		Box bCenter1, bCenter2, bCenter3;
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter1 = Box.createHorizontalBox());
		bCenter1.add(lblHoaDon = new JLabel("Danh sách hóa đơn"));
		lblHoaDon.setForeground(new Color(104, 109, 224));
		lblHoaDon.setFont(new Font("Arial", Font.BOLD, 20));
		bCenter.add(Box.createVerticalStrut(10));

		String[] row = { "STT", "Mã hóa đơn", "Mã nhân viên", "Tên nhân viên", "Ngày lập hóa đơn", "Tổng tiền" };
		tableModel = new DefaultTableModel(row, 0);
		JScrollPane scroll = new JScrollPane();
		scroll.setViewportView(table = new JTable(tableModel));
		table.setAutoCreateRowSorter(true);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);
		table.setPreferredScrollableViewportSize(new Dimension(1050, 200));
		bCenter.add(bCenter2 = Box.createHorizontalBox());
		bCenter2.add(scroll);
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter3 = Box.createHorizontalBox());
		bCenter3.add(lblBieuDo = new JLabel("Biểu đồ thống kê"));
		lblBieuDo.setForeground(new Color(104, 109, 224));
		lblBieuDo.setFont(new Font("Arial", Font.BOLD, 20));
		bCenter.add(Box.createVerticalStrut(10));

		jpCenter.add(bCenter);

		// Thêm dữ liệu mẫu cho TreeMap (tháng, doanh thu)
		taoCayDoanhThu(dsdt.layDoanhThuTatCa());

		// Thiết lập Panel vẽ biểu đồ
		chartPanel = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				drawChart(g);
			}
		};
		chartPanel.setPreferredSize(new Dimension(1050, 300));

		jpCenter.add(chartPanel);
		add(jpCenter, BorderLayout.CENTER);

		btnDoanhThu.addActionListener(this);
//		btnSanPham.addActionListener(this);
//		btnKhachHang.addActionListener(this);

		quanLyMenu.addMenuListener(this);
		thongKeMenu.addMenuListener(this);
		dangXuatMenu.addMenuListener(this);

		btnThongKe.addActionListener(this);
		checkBoxNam.addActionListener(this);

		DocDuLieuDatabaseVaoTable();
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
		if (o.equals(btnKhachHang)) {
			new Gui_QuanLyKhachHang().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnThucPham)) {
			new Gui_QuanLyThucPham().setVisible(true);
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
		if (o.equals(btnThongKe)) {
			actionThongKe();
		}
		if (checkBoxNam.isSelected()) {
			checkBoxThang.setEnabled(true);
		} else {
			checkBoxThang.setEnabled(false);
		}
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

	private JLabel tongDoanhThu(ArrayList<DoanhThu> list_doanhThu) {
		double tongDoanhThu = 0;
		for (int i = 0; i < list_doanhThu.size(); i++) {
			DoanhThu doanhThu = list_doanhThu.get(i);
			tongDoanhThu += doanhThu.getDoanhThu();
		}
		return new JLabel(String.format("%,.0f VNĐ", tongDoanhThu));
	}

	private void taoCayDoanhThu(ArrayList<DoanhThu> list_doanhThu) {
		doanhThu.clear();
		for (int i = 0; i < list_doanhThu.size(); i++) {
			DoanhThu doanhThuThang = list_doanhThu.get(i);
			doanhThu.put(doanhThuThang.getThoiGian(), doanhThuThang.getDoanhThu());

		}
	}

	private void drawChart(Graphics g) {
		int width = getWidth() - 1050;
		int height = 320;
		int xOrigin = 70;
		int yOrigin = height - 50;

		// Vẽ trục
		g.drawLine(xOrigin, yOrigin, xOrigin + width, yOrigin); // Trục X
		g.drawLine(xOrigin, yOrigin, xOrigin, 50); // Trục Y

		// Thêm label cho trục Y
		g.drawString("Doanh thu", xOrigin - 60, yOrigin - height / 2 - 60); // Label cho trục Y

		// Xác định khoảng cách giữa các tháng
		int numberOfMonths = doanhThu.size();
		int xInterval = width / numberOfMonths;

		// Vẽ các điểm doanh thu
		int x = xOrigin;
		for (Map.Entry<Integer, Double> entry : doanhThu.entrySet()) {
			int thoiGian = entry.getKey();
			double doanhThu = entry.getValue();

			int barHeight = 0; // Tỷ lệ chiều cao cột
			if(doanhThu > 1000000) {
				barHeight = (int) (doanhThu / 100000);
			}
			else {
				barHeight = (int) (doanhThu / 10000);
			}
			int y = yOrigin - barHeight;

			// Vẽ cột doanh thu cho từng tháng
			g.setColor(Color.BLUE);
			g.fillRect(x + 1, y + 1, xInterval - 10, barHeight);
			g.setColor(Color.BLACK);
			if (checkBoxNam.isSelected() && cbNam.getSelectedIndex() != 0) {
				if (checkBoxThang.isSelected()) {
					g.drawString("Ngày " + thoiGian, x + 5, yOrigin + 15);
				} else {
					g.drawString("Tháng " + thoiGian, x + 5, yOrigin + 15);
				}
			} else {
				g.drawString("Năm " + thoiGian, x + 5, yOrigin + 15);
			}
			g.drawString(String.format("%,.0f VNĐ", doanhThu), x + 5, y - 5);

			x += xInterval;
		}
	}

	private void actionThongKe() {
		// TODO Auto-generated method stub
		if (checkBoxNam.isSelected()) {
			if (cbNam.getSelectedIndex() == 0) {
				ArrayList<DoanhThu> list_doanhThu = dsdt.layDoanhThuTatCa();
				taoCayDoanhThu(list_doanhThu);
				lblTong.setVisible(false);
				bWest7.add(lblTong = tongDoanhThu(list_doanhThu));
				lblTong.setFont(new Font("Arial", Font.BOLD, 20));
				lblTong.setForeground(Color.red);
				lblTong.setVisible(true);
				XoaDataTrenModel();
				DocDuLieuDatabaseVaoTable();
			} else {
				// Có sql thì chạy được
				String nam = cbNam.getSelectedItem().toString();
				String[] parts = nam.split(" ");
				String numberPart_nam = parts[1];
				ArrayList<DoanhThu> list_doanhThu = dsdt.layDoanhThuTrongNam(numberPart_nam);
				taoCayDoanhThu(list_doanhThu);
				lblTong.setVisible(false);
				bWest7.add(lblTong = tongDoanhThu(list_doanhThu));
				lblTong.setFont(new Font("Arial", Font.BOLD, 20));
				lblTong.setForeground(Color.red);
				lblTong.setVisible(true);
				XoaDataTrenModel();
				ArrayList<HoaDon> list = dshd.timHoaDonTheoNamLap(numberPart_nam);
				if (list != null) {
					XoaDataTrenModel();
					int i = 0;
					for (HoaDon hoaDon : list) {
						tableModel.addRow(
								new Object[] { i + 1, hoaDon.getMaHoaDon(), hoaDon.getNhanVien().getMaNhanVien(),
										hoaDon.getNhanVien().getHoTen(), hoaDon.getNgayLap(), hoaDon.getTongTien() });
						i++;
					}
				}
			}
		}
		if (checkBoxNam.isSelected() && checkBoxThang.isSelected()) {
			if (cbNam.getSelectedIndex() == 0) {
				JOptionPane.showMessageDialog(null, "Vui lòng chọn năm để thống kê theo tháng.");
				return;
			} else {
				// Có sql thì chạy được
				String nam = cbNam.getSelectedItem().toString();
				String[] parts_nam = nam.split(" ");
				String numberPart_nam = parts_nam[1];
				String thang = cbThang.getSelectedItem().toString();
				String[] parts_thang = thang.split(" ");
				String numberPart_thang = parts_thang[1];
				ArrayList<DoanhThu> list_doanhThu = dsdt.layDoanhThuTrongThang(numberPart_nam, numberPart_thang);
				if (list_doanhThu.size() != 0) {
					taoCayDoanhThu(list_doanhThu);
					lblTong.setVisible(false);
					bWest7.add(lblTong = tongDoanhThu(list_doanhThu));
					lblTong.setFont(new Font("Arial", Font.BOLD, 20));
					lblTong.setForeground(Color.red);
					lblTong.setVisible(true);
					XoaDataTrenModel();
					ArrayList<HoaDon> list = dshd.timHoaDonTheoNamLap(numberPart_nam, numberPart_thang);
					if (list != null) {
						XoaDataTrenModel();
						int i = 0;
						for (HoaDon hoaDon : list) {
							tableModel.addRow(new Object[] { i + 1, hoaDon.getMaHoaDon(),
									hoaDon.getNhanVien().getMaNhanVien(), hoaDon.getNhanVien().getHoTen(),
									hoaDon.getNgayLap(), hoaDon.getTongTien() });
							i++;
						}
					}
				} else {
					JOptionPane.showMessageDialog(null, thang + " không có thống kê doanh thu.");
				}
			}
		}
		chartPanel.setVisible(false);
		chartPanel = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				drawChart(g);
			}
		};
		chartPanel.setPreferredSize(new Dimension(1050, 300));
		chartPanel.setVisible(true);
		jpCenter.add(chartPanel);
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
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));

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
		new Gui_ThongKeDoanhThu().setVisible(true);
	}
}