/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ASUS
 */
public class TransEDU extends javax.swing.JPanel {

    private String idTerpilih = "";
    /**
     * Creates new form TransEDU
     */
    public TransEDU() {
        initComponents();
        // Memuat isi Combo Box dari Database
        loadComboKegiatan();
        loadComboPetugas();
        
        // Memanggil data saat form pertama kali dibuka
        loadDataEdukasi();
        kosong();
        
        // Membuat Text Field bantuan menjadi Read-Only (hanya bisa dibaca)
        txtNamaKegiatan.setEditable(false);
        txtNamaPetugas.setEditable(false);
        
        // EVENT AUTO-FILL: Saat user memilih ID Kegiatan di Combo Box
        txtIDKegiatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cariDataKegiatan();
            }
        });
        
        // EVENT AUTO-FILL: Saat user memilih ID Petugas di Combo Box
        txtIDPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cariDataPetugas();
            }
        });
    }
    
    // --- METHOD MENGISI COMBO BOX ---
    private void loadComboKegiatan() {
        txtIDKegiatan.removeAllItems();
        txtIDKegiatan.addItem("- Pilih Kegiatan -");
        try {
            ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery("SELECT id_kegiatan FROM kegiatan");
            while (res.next()) {
                txtIDKegiatan.addItem(res.getString("id_kegiatan"));
            }
        } catch (Exception e) {
            System.out.println("Gagal load combo kegiatan: " + e.getMessage());
        }
    }

    private void loadComboPetugas() {
        txtIDPetugas.removeAllItems();
        txtIDPetugas.addItem("- Pilih Petugas -");
        try {
            ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery("SELECT id_petugas FROM petugas");
            while (res.next()) {
                txtIDPetugas.addItem(res.getString("id_petugas"));
            }
        } catch (Exception e) {
            System.out.println("Gagal load combo petugas: " + e.getMessage());
        }
    }

    // --- METHOD AUTO-FILL ---
    private void cariDataKegiatan() {
        if (txtIDKegiatan.getSelectedIndex() > 0) {
            try {
                String id = txtIDKegiatan.getSelectedItem().toString();
                String sql = "SELECT t.nama AS nama_kegiatan, t.id_petugas "
                           + "FROM topik t WHERE t.id_kegiatan = '" + id + "'";
                
                ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery(sql);
                if (res.next()) {
                    txtNamaKegiatan.setText(res.getString("nama_kegiatan"));
                    
                    // Otomatis memilih ID Petugas yang bersangkutan di Combo Box Petugas
                    String idPetugas = res.getString("id_petugas");
                    txtIDPetugas.setSelectedItem(idPetugas); 
                }
            } catch (Exception e) {
                System.out.println("Gagal Auto-fill Kegiatan: " + e.getMessage());
            }
        } else {
            txtNamaKegiatan.setText("");
            if (txtIDPetugas.getItemCount() > 0) {
                txtIDPetugas.setSelectedIndex(0);
            }
        }
    }

    private void cariDataPetugas() {
        if (txtIDPetugas.getSelectedIndex() > 0) {
            try {
                String id = txtIDPetugas.getSelectedItem().toString();
                String sql = "SELECT nama FROM petugas WHERE id_petugas = '" + id + "'";
                
                ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery(sql);
                if (res.next()) {
                    txtNamaPetugas.setText(res.getString("nama"));
                }
            } catch (Exception e) {
                System.out.println("Gagal Auto-fill Petugas: " + e.getMessage());
            }
        } else {
            txtNamaPetugas.setText("");
        }
    }

    // --- METHOD MENAMPILKAN DATA (JOIN 3 TABEL) ---
    private void loadDataEdukasi() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Kegiatan");
        model.addColumn("Nama Kegiatan");
        model.addColumn("Nama Petugas");
        model.addColumn("Keluhan");
        model.addColumn("Solusi");
        model.addColumn("Tgl Periksa");

        try {
            String sql = "SELECT te.id_kegiatan, t.nama AS nama_kegiatan, p.nama AS nama_petugas, "
                       + "te.keluhan, te.solusi, te.tgl_pemeriksaan "
                       + "FROM trans_edukasi te "
                       + "JOIN topik t ON te.id_kegiatan = t.id_kegiatan "
                       + "JOIN petugas p ON t.id_petugas = p.id_petugas "
                       + "ORDER BY te.tgl_pemeriksaan DESC";
                       
            ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery(sql);
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_kegiatan"),
                    res.getString("nama_kegiatan"),
                    res.getString("nama_petugas"),
                    res.getString("keluhan"),
                    res.getString("solusi"),
                    res.getString("tgl_pemeriksaan")
                });
            }
            tabel.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data tabel: " + e.getMessage());
        }
    }

    // --- METHOD BERSIHKAN KOLOM ---
    private void kosong() {
        idTerpilih = "";
        if (txtIDKegiatan.getItemCount() > 0) txtIDKegiatan.setSelectedIndex(0);
        if (txtIDPetugas.getItemCount() > 0) txtIDPetugas.setSelectedIndex(0);
        txtNamaKegiatan.setText("");
        txtNamaPetugas.setText("");
        txtKeluhan.setText("");
        txtSolusi.setText("");
        txtTglPemeriksaan.setDate(null);
        txtCari.setText("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtKeluhan = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtSolusi = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersihkan = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        btnCari = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        txtTglPemeriksaan = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        txtNamaKegiatan = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtNamaPetugas = new javax.swing.JTextField();
        txtIDPetugas = new javax.swing.JComboBox<>();
        txtIDKegiatan = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1011, 575));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Transaksi Edukasi");

        jLabel2.setText("ID Kegiatan");

        jLabel3.setText("Keluhan");

        jLabel4.setText("Solusi");

        jLabel5.setText("Tanggal Pemeriksaan");

        txtKeluhan.setColumns(20);
        txtKeluhan.setRows(5);
        jScrollPane1.setViewportView(txtKeluhan);

        txtSolusi.setColumns(20);
        txtSolusi.setRows(5);
        jScrollPane2.setViewportView(txtSolusi);

        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tabel);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersihkan.setText("Bersihkan");
        btnBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihkanActionPerformed(evt);
            }
        });

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        jLabel6.setText("Nama Kegiatan");

        jLabel7.setText("ID Petugas");

        jLabel8.setText("Nama Petugas");

        txtIDPetugas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));

        txtIDKegiatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSimpan)
                                .addGap(40, 40, 40)
                                .addComponent(btnEdit)
                                .addGap(44, 44, 44)
                                .addComponent(btnHapus)
                                .addGap(35, 35, 35)
                                .addComponent(btnBersihkan))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(39, 39, 39)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                                    .addComponent(txtNamaKegiatan)
                                    .addComponent(txtIDKegiatan, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtTglPemeriksaan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(txtIDPetugas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(txtNamaPetugas)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(81, 81, 81)
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCari)))))
                .addGap(109, 109, 109))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(btnKembali))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIDPetugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaPetugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIDKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(89, 89, 89)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTglPemeriksaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnEdit)
                            .addComponent(btnHapus)
                            .addComponent(btnBersihkan)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addGap(10, 10, 10)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(71, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihkanActionPerformed
        // TODO add your handling code here:
        kosong();
    }//GEN-LAST:event_btnBersihkanActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        try {
            if(txtIDKegiatan.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(this, "Pilih ID Kegiatan terlebih dahulu!"); return;
            }
            if(txtTglPemeriksaan.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Pilih Tanggal Pemeriksaan terlebih dahulu!"); return;
            }
            
            String sql = "INSERT INTO trans_edukasi (id_kegiatan, keluhan, solusi, tgl_pemeriksaan) VALUES (?,?,?,?)";
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtIDKegiatan.getSelectedItem().toString());
            pst.setString(2, txtKeluhan.getText());
            pst.setString(3, txtSolusi.getText()); // Tipe VARCHAR
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String tanggal = sdf.format(txtTglPemeriksaan.getDate());
            pst.setString(4, tanggal);
            
            pst.execute();
            JOptionPane.showMessageDialog(this, "Data Transaksi Edukasi Tersimpan!");
            loadDataEdukasi(); 
            kosong();
        } catch (java.sql.SQLIntegrityConstraintViolationException fk) {
            JOptionPane.showMessageDialog(this, "Gagal: Terdapat masalah Constraint pada Database!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal Simpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void tabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelMouseClicked
        // TODO add your handling code here:
        int baris = tabel.getSelectedRow();
        if (baris != -1) {
            idTerpilih = tabel.getValueAt(baris, 0).toString(); // id_kegiatan
            txtIDKegiatan.setSelectedItem(idTerpilih); // Set di Combo Box
            
            txtKeluhan.setText(tabel.getValueAt(baris, 3) != null ? tabel.getValueAt(baris, 3).toString() : "");
            txtSolusi.setText(tabel.getValueAt(baris, 4) != null ? tabel.getValueAt(baris, 4).toString() : "");
            
            try {
                // Parsing tanggal dari tabel kembali ke JDateChooser
                if (tabel.getValueAt(baris, 5) != null) {
                    java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(tabel.getValueAt(baris, 5).toString());
                    txtTglPemeriksaan.setDate(date);
                } else {
                    txtTglPemeriksaan.setDate(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_tabelMouseClicked

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        if (idTerpilih.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel terlebih dahulu!");
            return;
        }
        try {
            String sql = "UPDATE trans_edukasi SET keluhan=?, solusi=?, tgl_pemeriksaan=? WHERE id_kegiatan=?";
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, txtKeluhan.getText());
            pst.setString(2, txtSolusi.getText()); // VARCHAR
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String tanggal = sdf.format(txtTglPemeriksaan.getDate());
            pst.setString(3, tanggal);
            
            pst.setString(4, idTerpilih); // Berdasarkan ID yang diklik sebelumnya
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data Berhasil Diperbarui!");
            loadDataEdukasi(); 
            kosong();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal Edit: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        if (idTerpilih.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel terlebih dahulu!");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "Yakin hapus data transaksi?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == 0) {
            try {
                Connection conn = Koneksi.getKoneksi();
                PreparedStatement pst = conn.prepareStatement("DELETE FROM trans_edukasi WHERE id_kegiatan=?");
                pst.setString(1, idTerpilih);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus!");
                loadDataEdukasi(); 
                kosong();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal Hapus: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String key = txtCari.getText();
        if (key.trim().isEmpty()) {
            loadDataEdukasi();
            return;
        }

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Kegiatan");
        model.addColumn("Nama Kegiatan");
        model.addColumn("Nama Petugas");
        model.addColumn("Keluhan");
        model.addColumn("Solusi");
        model.addColumn("Tgl Periksa");
        tabel.setModel(model);

        try {
            String sql = "SELECT te.id_kegiatan, t.nama AS nama_kegiatan, p.nama AS nama_petugas, "
                       + "te.keluhan, te.solusi, te.tgl_pemeriksaan "
                       + "FROM trans_edukasi te "
                       + "JOIN topik t ON te.id_kegiatan = t.id_kegiatan "
                       + "JOIN petugas p ON t.id_petugas = p.id_petugas "
                       + "WHERE te.id_kegiatan LIKE ? OR t.nama LIKE ? OR p.nama LIKE ?";
                       
            PreparedStatement pst = Koneksi.getKoneksi().prepareStatement(sql);
            pst.setString(1, "%" + key + "%");
            pst.setString(2, "%" + key + "%");
            pst.setString(3, "%" + key + "%");
            
            ResultSet res = pst.executeQuery();
            boolean adaData = false;
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("id_kegiatan"),
                    res.getString("nama_kegiatan"),
                    res.getString("nama_petugas"),
                    res.getString("keluhan"),
                    res.getString("solusi"),
                    res.getString("tgl_pemeriksaan")
                });
                adaData = true;
            }
            if (!adaData) {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan!");
                loadDataEdukasi();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Pencarian gagal: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersihkan;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tabel;
    private javax.swing.JTextField txtCari;
    private javax.swing.JComboBox<String> txtIDKegiatan;
    private javax.swing.JComboBox<String> txtIDPetugas;
    private javax.swing.JTextArea txtKeluhan;
    private javax.swing.JTextField txtNamaKegiatan;
    private javax.swing.JTextField txtNamaPetugas;
    private javax.swing.JTextArea txtSolusi;
    private com.toedter.calendar.JDateChooser txtTglPemeriksaan;
    // End of variables declaration//GEN-END:variables
}
