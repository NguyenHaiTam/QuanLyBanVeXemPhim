package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.AbstractButton;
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
import dao.Dao_ThucPham;
import entity.HoaDon;
import entity.VePhim;

public class Gui_QuanLyVe extends JFrame implements ActionListener, MenuListener {
	private JMenu quanLyMenu;
	private JMenu banHangMenu;
	private JMenu thongKeMenu;
	private JMenu dangXuatMenu;
	private JToolBar toolBar = new JToolBar();
	private JButton btnPhim;
	private JButton btnSuatChieu;
	private JButton btnThucPham;
	private JButton btnKhachHang;
	private JButton btnNhanVien;
	private JButton btnHoaDon;
	private JButton btnVe;
	private JRadioButton radMa;
	private JTextField txtTimMa;
	private JButton btnTim;
	private DefaultTableModel tableModel;
	private JTable table;
	private JButton btnInVe;
	private JButton btnXoa;
	private JRadioButton radSapXepMa;
	private JRadioButton radSapXepTien;
	private JButton btnSapXep;
	private JLabel lblTimTheoMa;
	private JButton btnTimTheoMa;
	private AbstractButton btnTaiKhoan;
	private Dao_ThucPham dsvp;
	private JButton btnDoanhThu;

	public Gui_QuanLyVe() {
		setTitle("Quản lý vé phim");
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
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnVe = createControlButton("Vé", "image//ticket-icon.png", 40, 40));
		btnVe.setBackground(new Color(104, 109, 224));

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
		bWest1.add(lblTitle = new JLabel("Tra cứu vé phim"));
		lblTitle.setForeground(new Color(104, 109, 224));
		lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest2 = Box.createHorizontalBox());
		bWest2.add(lblTimTheoMa = new JLabel("Tìm nhân viên theo mã:  "));
//		bWest2.add(Box.createHorizontalStrut(85));
		bWest2.add(txtTimMa = new JTextField());
		bWest2.add(btnTimTheoMa = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest3 = Box.createHorizontalBox());
		JLabel lblSapXep;
		bWest3.add(lblSapXep = new JLabel("Sắp xếp vé phim theo tiêu chí"));
		lblSapXep.setForeground(new Color(104, 109, 224));
		lblSapXep.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest4 = Box.createHorizontalBox());
		bWest4.add(radSapXepMa = new JRadioButton("Sắp xếp theo mã vé phim"));
		bWest4.add(Box.createHorizontalStrut(100));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest5 = Box.createHorizontalBox());
		bWest5.add(radSapXepTien = new JRadioButton("Sắp xếp theo đơn giá"));
		bWest5.add(Box.createHorizontalStrut(124));
		ButtonGroup groupSapXep = new ButtonGroup();
		groupSapXep.add(radSapXepMa);
		groupSapXep.add(radSapXepTien);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest6 = Box.createHorizontalBox());
		bWest6.add(btnSapXep = new JButton("Sắp xếp"));

		jpWest.add(bWest);
		add(jpWest, BorderLayout.WEST);

		JPanel jpCenter = new JPanel();
		jpCenter.setBackground(Color.white);
		Box bCenter = Box.createVerticalBox();
		bCenter.setBackground(Color.blue);
		Box bCenter1, bCenter2;
		bCenter.add(Box.createVerticalStrut(30));

		String[] row = { "STT", "Mã vé phim", "Mã phòng chiếu", "Tên phim", "Ngày chiếu", "Suất chiếu", "Mã ghế", "Giá",
				"Mô tả" };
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
		bCenter2.add(Box.createHorizontalStrut(10));
		bCenter2.add(btnInVe = new JButton("In vé phim"));
		bCenter2.add(Box.createHorizontalStrut(20));
		bCenter2.add(btnXoa = new JButton("Xóa"));
		bCenter2.add(Box.createHorizontalStrut(10));

		jpCenter.add(bCenter);
		add(jpCenter, BorderLayout.CENTER);

		btnPhim.addActionListener(this);
		btnSuatChieu.addActionListener(this);
		btnThucPham.addActionListener(this);
		btnKhachHang.addActionListener(this);
		btnNhanVien.addActionListener(this);
		btnHoaDon.addActionListener(this);
		btnVe.addActionListener(this);

		btnInVe.addActionListener(this);
		btnXoa.addActionListener(this);
		btnTimTheoMa.addActionListener(this);

		quanLyMenu.addMenuListener(this);
		banHangMenu.addMenuListener(this);
		thongKeMenu.addMenuListener(this);
		dangXuatMenu.addMenuListener(this);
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
		if (o.equals(btnInVe)) {
			String maHoaDon = ""; // Bạn có thể lấy mã hóa đơn từ bảng nếu cần
			new Gui_InVe(this, maHoaDon).setVisible(true);
		}
		if (o.equals(btnDoanhThu)) {
			new Gui_ThongKeDoanhThu().setVisible(true);
			this.setVisible(false);
		}

//		if (o.equals(btnXoa))
//			actionXoa();
//		if (o.equals(btnTim))
//			actionTim();
//		if (o.equals(btnSapXep))
//			actionSapXep();
	}

//	private void actionSapXep() {
//		// TODO Auto-generated method stub
//		if (radSapXepMa.isSelected()) {
//			ArrayList<VePhim> list = dsvp.sapXepVePhimTheoMa();
//			XoaDataTrenModel();
//			int i = 0;
//			for (VePhim vePhim : list) {
//				tableModel.addRow(new Object[] { i + 1, vePhim.getMaSanPham(), vePhim.getTenSanPham(),
//						vePhim.getPhim().getTenPhim(), vePhim.getPhongChieu().getTenPhong(), vePhim.getGhe().getMaGhe(),
//						vePhim.getSuatChieu().getMaSuatChieu(), vePhim.getDonGia(), vePhim.getPhim().getMoTa() });
//			}
//		}
//		if (radSapXepTien.isSelected()) {
//			ArrayList<VePhim> list = dsvp.sapXepVePhimGia();
//			XoaDataTrenModel();
//			int i = 0;
//			for (VePhim vePhim : list) {
//				tableModel.addRow(new Object[] { i + 1, vePhim.getMaSanPham(), vePhim.getTenSanPham(),
//						vePhim.getPhim().getTenPhim(), vePhim.getPhongChieu().getTenPhong(), vePhim.getGhe().getMaGhe(),
//						vePhim.getSuatChieu().getMaSuatChieu(), vePhim.getDonGia(), vePhim.getPhim().getMoTa() });
//			}
//		}
//	}
//
//	private void actionTim() {
//		// TODO Auto-generated method stub
//		String timMaVP = txtTimMa.getText().trim();
//		ArrayList<VePhim> list = dsvp.timVePhimTheoMa(timMaVP);
//		if (timMaVP.isBlank()) {
//			DocDuLieuDatabaseVaoTable();
//		} else {
//			if (list != null) {
//				XoaDataTrenModel();
//				int i = 0;
//				for (VePhim vePhim : list) {
//					tableModel.addRow(new Object[] { i + 1, vePhim.getMaSanPham(), vePhim.getTenSanPham(),
//							vePhim.getPhim().getTenPhim(), vePhim.getPhongChieu().getTenPhong(),
//							vePhim.getGhe().getMaGhe(), vePhim.getSuatChieu().getMaSuatChieu(), vePhim.getDonGia(),
//							vePhim.getPhim().getMoTa() });
//				}
//			} else {
//				JOptionPane.showMessageDialog(null, "Không tìm thấy.");
//				txtTimMa.requestFocus();
//				txtTimMa.selectAll();
//			}
//		}
//	}
//
//	private void actionXoa() {
//		// TODO Auto-generated method stub
//		int row = table.getSelectedRow();
//		if (row != -1) {
//			String maVePhim = (String) table.getModel().getValueAt(row, 1);
//			int hoiNhac = JOptionPane.showConfirmDialog(this, "Bạn có thật sự muốn xóa? ", "Chú ý",
//					JOptionPane.YES_NO_OPTION);
//			if (hoiNhac == JOptionPane.YES_OPTION)
//				if (dsvp.xoaVePhim(maVePhim)) {
//					tableModel.removeRow(row);
//				}
//		}
//	}
//
//	private void DocDuLieuDatabaseVaoTable() {
//		Dao_ThucPham dsvp = new Dao_ThucPham();
//		ArrayList<VePhim> list = dsvp.layDanhSachVePhim();
//		int i = 0;
//		for (VePhim vePhim : list) {
//			tableModel.addRow(new Object[] { i + 1, vePhim.getMaSanPham(), vePhim.getTenSanPham(),
//					vePhim.getPhim().getTenPhim(), vePhim.getPhongChieu().getTenPhong(), vePhim.getGhe().getMaGhe(),
//					vePhim.getSuatChieu().getMaSuatChieu(), vePhim.getDonGia(), vePhim.getPhim().getMoTa() });
//		}
//		table.setModel(tableModel);
//	}
//
//	public void XoaDataTrenModel() {
//		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
//		dtm.getDataVector().removeAllElements();
//	}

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
//		if (sourceMenu.getText().equals("Bán hàng")) {
//			chinhMauMenu(banHangMenu, thongKeMenu, quanLyMenu);
//			toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(createControlButton("Suất chiếu", "image//suatChieu-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//
//			toolBar.revalidate();
//			toolBar.repaint();
//
//			btnPhim.addActionListener(this);
//		}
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
		new Gui_QuanLyVe().setVisible(true);
	}
}
