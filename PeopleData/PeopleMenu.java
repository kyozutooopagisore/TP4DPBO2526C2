import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PeopleMenu extends JFrame {
    // === DEKLARASI KOMPONEN GUI ===
    // Komponen ini terhubung langsung dengan nama variabel di file PeopleMenu.form
    private JPanel mainPanel;
    private JLabel titleLabel;
    private JTextField idField;
    private JTextField namaField;
    private JTextField tahunLahir;
    private JComboBox<String> kategoriComboBox;
    private JComboBox<String> jkComboBox;
    private JButton addUpdateButton;
    private JButton deleteButton;
    private JButton cancelButton;
    private JScrollPane tableScrollPane;
    private JTable personTable;

    // Model data untuk mengelola isi dan struktur kolom pada JTable
    private DefaultTableModel tableModel;

    // CONSTRUCTOR: Dipanggil otomatis saat window GUI dibuat
    public PeopleMenu() {
        // Mengatur panel utama window dari GUI Designer
        setContentPane(mainPanel);
        setTitle("Aplikasi Data Person / Masyarakat");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Memosisikan window tepat di tengah layar

        // 1. Inisialisasi struktur kolom dan konfigurasi tabel
        initTable();

        // 2. Mengisi pilihan dropdown pada ComboBox
        initComboBoxes();

        // 3. Memasang listener aksi pada tabel dan tombol-tombol
        initListeners();
    }

    // Method untuk menyiapkan struktur kolom dan model data pada JTable
    private void initTable() {
        // Mencegah sel tabel diedit langsung lewat double-click oleh user
        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Menambahkan header kolom ke model tabel
        tableModel.addColumn("ID");
        tableModel.addColumn("Nama");
        tableModel.addColumn("Tahun Lahir");
        tableModel.addColumn("Kategori");
        tableModel.addColumn("Jenis Kelamin");

        // Menghubungkan model data ke komponen personTable
        personTable.setModel(tableModel);
    }

    // Method untuk mengisi daftar pilihan pada JComboBox
    private void initComboBoxes() {
        // Mengisi opsi Kategori
        kategoriComboBox.removeAllItems();
        kategoriComboBox.addItem("-- Pilih Kategori --");
        kategoriComboBox.addItem("Masyarakat Umum");
        kategoriComboBox.addItem("Pelajar / Mahasiswa");
        kategoriComboBox.addItem("PNS / TNI / Polri");
        kategoriComboBox.addItem("Wiraswasta");

        // Mengisi opsi Jenis Kelamin
        jkComboBox.removeAllItems();
        jkComboBox.addItem("-- Pilih Jenis Kelamin --");
        jkComboBox.addItem("Laki-Laki");
        jkComboBox.addItem("Perempuan");
    }

    // Method untuk menangani seluruh event (klik baris tabel & klik tombol)
    private void initListeners() {
        // --- 1. LISTENER KLIK BARIS TABEL (PINDAHKAN DATA KE FORM) ---
        personTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                // Mencegah event dipanggil 2 kali saat proses pemilih baris
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = personTable.getSelectedRow();
                    if (selectedRow != -1) {
                        // Ambil data dari baris terpilih di tabel dan tampilkan ke form input
                        idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                        namaField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                        tahunLahir.setText(tableModel.getValueAt(selectedRow, 2).toString());
                        kategoriComboBox.setSelectedItem(tableModel.getValueAt(selectedRow, 3).toString());
                        jkComboBox.setSelectedItem(tableModel.getValueAt(selectedRow, 4).toString());

                        // Ubah teks tombol utama dari "Add" menjadi "Update"
                        addUpdateButton.setText("Update");
                    }
                }
            }
        });

        // --- 2. AKSI TOMBOL ADD / UPDATE ---
        addUpdateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengambil input teks dari form
                String id = idField.getText().trim();
                String nama = namaField.getText().trim();
                String thnLahir = tahunLahir.getText().trim();
                String kategori = (String) kategoriComboBox.getSelectedItem();
                String jk = (String) jkComboBox.getSelectedItem();

                // Validasi: Pastikan input tidak ada yang kosong dan ComboBox dipilih
                if (id.isEmpty() || nama.isEmpty() || thnLahir.isEmpty() ||
                        kategoriComboBox.getSelectedIndex() == 0 || jkComboBox.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(PeopleMenu.this,
                            "Harap lengkapi semua data input!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int selectedRow = personTable.getSelectedRow();
                if (selectedRow == -1) {
                    // MODE ADD: Tambah baris data baru jika tidak ada baris yang diklik
                    tableModel.addRow(new Object[]{id, nama, thnLahir, kategori, jk});
                    JOptionPane.showMessageDialog(PeopleMenu.this,
                            "Data berhasil ditambahkan!",
                            "Sukses",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // MODE UPDATE: Perbarui data baris terpilih jika sedang memilih baris
                    tableModel.setValueAt(id, selectedRow, 0);
                    tableModel.setValueAt(nama, selectedRow, 1);
                    tableModel.setValueAt(thnLahir, selectedRow, 2);
                    tableModel.setValueAt(kategori, selectedRow, 3);
                    tableModel.setValueAt(jk, selectedRow, 4);
                    JOptionPane.showMessageDialog(PeopleMenu.this,
                            "Data berhasil diperbarui!",
                            "Sukses",
                            JOptionPane.INFORMATION_MESSAGE);
                }

                // Bersihkan form input dan reset status tombol setelah simpan/update
                resetForm();
            }
        });

        // --- 3. AKSI TOMBOL DELETE (DENGAN CONFIRMATION PROMPT) ---
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengambil indeks baris yang sedang dipilih pada tabel
                int selectedRow = personTable.getSelectedRow();

                // Cek apakah user sudah memilih baris di tabel
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(PeopleMenu.this,
                            "Pilih baris data pada tabel yang ingin dihapus!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Popup Konfirmasi sebelum data benar-benar dihapus
                int confirm = JOptionPane.showConfirmDialog(
                        PeopleMenu.this,
                        "Apakah kamu yakin ingin menghapus data ini?",
                        "Konfirmasi Hapus Data",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                // Jika user menekan tombol 'Yes' (YES_OPTION)
                if (confirm == JOptionPane.YES_OPTION) {
                    tableModel.removeRow(selectedRow);
                    resetForm();
                    JOptionPane.showMessageDialog(PeopleMenu.this,
                            "Data berhasil dihapus!",
                            "Sukses",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // --- 4. AKSI TOMBOL CANCEL ---
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengosongkan seluruh form input dan membatalkan seleksi tabel
                resetForm();
            }
        });
    }

    // Method pembantu untuk mengosongkan seluruh field input dan mereset status tombol
    private void resetForm() {
        idField.setText("");
        namaField.setText("");
        tahunLahir.setText("");
        kategoriComboBox.setSelectedIndex(0);
        jkComboBox.setSelectedIndex(0);

        // Bersihkan seleksi baris pada tabel dan kembalikan label tombol ke "Add"
        personTable.clearSelection();
        addUpdateButton.setText("Add");

        idField.requestFocus(); // Mengembalikan kursor ke field ID
    }

    // MAIN METHOD: Entry point untuk menjalankan aplikasi
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PeopleMenu frame = new PeopleMenu();
            frame.setVisible(true);
        });
    }
}