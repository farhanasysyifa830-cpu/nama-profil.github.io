import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class ObatCRUD extends JFrame {

    JTextField txtNama, txtJenis, txtStok, txtHarga;
    JButton btnSimpan, btnUbah, btnHapus, btnAuto;
    JTable table;
    DefaultTableModel model;

    public ObatCRUD() {
        setTitle("Aplikasi Data Obat - Rumah Sakit");
        setSize(700, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Nama Obat");
        l1.setBounds(20, 20, 100, 25); add(l1);
        txtNama = new JTextField();
        txtNama.setBounds(130, 20, 150, 25); add(txtNama);

        JLabel l2 = new JLabel("Jenis Obat");
        l2.setBounds(20, 60, 100, 25); add(l2);
        txtJenis = new JTextField();
        txtJenis.setBounds(130, 60, 150, 25); add(txtJenis);

        JLabel l3 = new JLabel("Stok");
        l3.setBounds(20, 100, 100, 25); add(l3);
        txtStok = new JTextField();
        txtStok.setBounds(130, 100, 150, 25); add(txtStok);

        JLabel l4 = new JLabel("Harga");
        l4.setBounds(20, 140, 100, 25); add(l4);
        txtHarga = new JTextField();
        txtHarga.setBounds(130, 140, 150, 25); add(txtHarga);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 180, 80, 25); add(btnSimpan);

        btnUbah = new JButton("Ubah");
        btnUbah.setBounds(110, 180, 80, 25); add(btnUbah);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(200, 180, 80, 25); add(btnHapus);

        btnAuto = new JButton("Data Otomatis");
        btnAuto.setBounds(290, 180, 130, 25); add(btnAuto);

        model = new DefaultTableModel(
            new String[]{"ID", "Nama Obat", "Jenis", "Stok", "Harga"}, 0
        );
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 220, 640, 120);
        add(sp);

        tampilData();
        aksi();
    }

    void tampilData() {
        model.setRowCount(0);
        try {
            ResultSet rs = KoneksiMySQL.getConnection()
                .createStatement()
                .executeQuery("SELECT * FROM obat");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama_obat"),
                    rs.getString("jenis_obat"),
                    rs.getInt("stok"),
                    rs.getInt("harga")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void aksi() {

        // SIMPAN
        btnSimpan.addActionListener(e -> {
            try {
                PreparedStatement ps = KoneksiMySQL.getConnection()
                    .prepareStatement(
                        "INSERT INTO obat VALUES (NULL,?,?,?,?)"
                    );
                ps.setString(1, txtNama.getText());
                ps.setString(2, txtJenis.getText());
                ps.setInt(3, Integer.parseInt(txtStok.getText()));
                ps.setInt(4, Integer.parseInt(txtHarga.getText()));
                ps.executeUpdate();
                tampilData();
            } catch (NumberFormatException | SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // HAPUS
        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                try {
                    int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                    PreparedStatement ps = KoneksiMySQL.getConnection()
                        .prepareStatement("DELETE FROM obat WHERE id=?");
                    ps.setInt(1, id);
                    ps.executeUpdate();
                    tampilData();
                } catch (NumberFormatException | SQLException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        // DATA OTOMATIS 🔥
        btnAuto.addActionListener(e -> {
            String[] nama = {"Paracetamol", "Amoxicillin", "OBH", "Vitamin C", "Antasida"};
            String[] jenis = {"Tablet", "Kapsul", "Sirup"};
            int i = (int)(Math.random() * nama.length);
            int j = (int)(Math.random() * jenis.length);

            txtNama.setText(nama[i]);
            txtJenis.setText(jenis[j]);
            txtStok.setText(String.valueOf(10 + (int)(Math.random() * 50)));
            txtHarga.setText(String.valueOf(3000 + (int)(Math.random() * 20000)));
        });
    }

    public static void main(String[] args) {
        new ObatCRUD().setVisible(true);
    }
}
