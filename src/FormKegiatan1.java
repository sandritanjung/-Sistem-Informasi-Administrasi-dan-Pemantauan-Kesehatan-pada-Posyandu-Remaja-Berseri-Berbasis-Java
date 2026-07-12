
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import javax.swing.JOptionPane;
import java.sql.*;


/**
 *
 * @author sandr
 */
public class FormKegiatan1 extends javax.swing.JPanel {

    // Mengubah idTerpilih menjadi integer (0) karena ID menggunakan angka
    private int idTerpilih = 0;
    
    /**
     * Creates new form FormKegiatan1
     */
    public FormKegiatan1() {
        initComponents();
        tampilComboTopik(); 
        loadData();
        kosong();
        
        // Mendaftarkan itemListener secara programmatic untuk interaksi ComboBox real-time
        txtIDKegiatan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                txtIDKegiatanItemStateChanged(evt);
            }
        });
    }
    
    private void tampilComboTopik() {
        try {
            Connection conn = Koneksi.getKoneksi();
            ResultSet res = conn.createStatement().executeQuery("SELECT id_kegiatan FROM topik ORDER BY id_kegiatan ASC");
            txtIDKegiatan.removeAllItems(); 
            txtIDKegiatan.addItem("-- Pilih ID Kegiatan --");
            while (res.next()) {
                txtIDKegiatan.addItem(res.getString("id_kegiatan"));
            }
        } catch (Exception e) { 
            System.out.println("Gagal load combo topik: " + e.getMessage());
        }
    }

    private void kosong() {
        if (txtIDKegiatan.getItemCount() > 0) txtIDKegiatan.setSelectedIndex(0);
        txtNamaKegiatan.setText("");
        txtDeskripsi.setText("");
        txtIDPJ.setText("");
        txtNamaPJ.setText("");
        txt_jmlTarget.setText("");
        txtCatatan.setText("");
        idTerpilih = 0;
    }

    private void loadData() {
        Object[] Baris = {"ID Kegiatan", "Nama Kegiatan", "Deskripsi", "ID PJ", "Nama PJ", "Target", "Catatan"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(null, Baris);
        tabel_kegiatan.setModel(model);

        try {
            Connection conn = Koneksi.getKoneksi();
            // Menggunakan INNER JOIN agar hanya data yang benar-benar tersimpan di kegiatan yang tampil di tabel
            String sql = "SELECT t.id_kegiatan, t.nama, t.deskripsi, t.id_petugas, p.nama AS nama_petugas, k.target, k.catatan "
                       + "FROM topik t INNER JOIN kegiatan k ON t.id_kegiatan = k.id_kegiatan "
                       + "JOIN petugas p ON t.id_petugas = p.id_petugas";
            ResultSet res = conn.createStatement().executeQuery(sql);
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getInt("id_kegiatan"),
                    res.getString("nama"),
                    res.getString("deskripsi"),
                    res.getString("id_petugas"),
                    res.getString("nama_petugas"),
                    res.getString("target"),
                    res.getString("catatan")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    // Logika autofill real-time menggunakan Integer pada ID Kegiatan
    private void txtIDKegiatanItemStateChanged(java.awt.event.ItemEvent evt) {                                              
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            if (txtIDKegiatan.getSelectedItem() == null || txtIDKegiatan.getSelectedIndex() == 0) {
                txtNamaKegiatan.setText(""); 
                txtDeskripsi.setText(""); 
                txtIDPJ.setText(""); 
                txtNamaPJ.setText("");
                txt_jmlTarget.setText("");
                txtCatatan.setText("");
                return;
            }
            try {
                Connection conn = Koneksi.getKoneksi();
                int selectedID = Integer.parseInt(txtIDKegiatan.getSelectedItem().toString());
                
                String sqlTopik = "SELECT t.nama, t.deskripsi, t.id_petugas, p.nama AS nama_petugas "
                                + "FROM topik t JOIN petugas p ON t.id_petugas = p.id_petugas WHERE t.id_kegiatan=" + selectedID;
                ResultSet resTopik = conn.createStatement().executeQuery(sqlTopik);
                if (resTopik.next()) {
                    txtNamaKegiatan.setText(resTopik.getString("nama"));
                    txtDeskripsi.setText(resTopik.getString("deskripsi"));
                    txtIDPJ.setText(resTopik.getString("id_petugas"));
                    txtNamaPJ.setText(resTopik.getString("nama_petugas"));
                }
                
                String sqlKeg = "SELECT target, catatan FROM kegiatan WHERE id_kegiatan=" + selectedID;
                ResultSet resKeg = conn.createStatement().executeQuery(sqlKeg);
                if (resKeg.next()) {
                    txt_jmlTarget.setText(resKeg.getString("target") != null ? resKeg.getString("target") : "");
                    txtCatatan.setText(resKeg.getString("catatan") != null ? resKeg.getString("catatan") : "");
                } else {
                    txt_jmlTarget.setText("");
                    txtCatatan.setText("");
                }
            } catch (Exception e) { 
                System.out.println("Error select ID kegiatan: " + e.getMessage());
            }
        }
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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNamaKegiatan = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtCatatan = new javax.swing.JTextArea();
        txtIDPJ = new javax.swing.JTextField();
        txtNamaPJ = new javax.swing.JTextField();
        txt_jmlTarget = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabel_kegiatan = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersihkan = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        txtIDKegiatan = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1011, 575));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setText("Data Kegiatan");

        jLabel3.setText("ID Kegiatan");

        jLabel4.setText("Nama Kegiatan");

        jLabel5.setText("Deskripsi");

        txtDeskripsi.setColumns(20);
        txtDeskripsi.setRows(5);
        jScrollPane1.setViewportView(txtDeskripsi);

        jLabel6.setText("ID PJ");

        jLabel7.setText("Nama PJ");

        jLabel8.setText("Jumlah Target");

        jLabel9.setText("Catatan");

        txtCatatan.setColumns(20);
        txtCatatan.setRows(5);
        jScrollPane2.setViewportView(txtCatatan);

        tabel_kegiatan.setModel(new javax.swing.table.DefaultTableModel(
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
        tabel_kegiatan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabel_kegiatanMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tabel_kegiatan);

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

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel9)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(btnSimpan)))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(btnEdit)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnHapus)
                                .addGap(31, 31, 31)
                                .addComponent(btnBersihkan)
                                .addGap(184, 184, 184))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtIDKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                                        .addComponent(txt_jmlTarget, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtNamaPJ, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtIDPJ, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtNamaKegiatan, javax.swing.GroupLayout.Alignment.LEADING)))
                                .addGap(123, 123, 123)))
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(156, 156, 156))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCari)
                            .addComponent(btnKembali)))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(btnKembali))
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtIDKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtNamaKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtIDPJ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtNamaPJ, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txt_jmlTarget, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnEdit)
                            .addComponent(btnSimpan)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnBersihkan)
                                .addComponent(btnHapus))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)))
                .addContainerGap(100, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        if (txtIDKegiatan.getSelectedIndex() == 0 || txt_jmlTarget.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silakan pilih ID Kegiatan dan isi Jumlah Target!");
            return;
        }
        try {
            Connection conn = Koneksi.getKoneksi();
            int idKeg = Integer.parseInt(txtIDKegiatan.getSelectedItem().toString());
            
            ResultSet rsCek = conn.createStatement().executeQuery("SELECT COUNT(*) AS total FROM kegiatan WHERE id_kegiatan=" + idKeg);
            rsCek.next();
            
            String sql;
            PreparedStatement pst;
            if (rsCek.getInt("total") > 0) {
                sql = "UPDATE kegiatan SET target=?, catatan=? WHERE id_kegiatan=?";
                pst = conn.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(txt_jmlTarget.getText()));
                pst.setString(2, txtCatatan.getText());
                pst.setInt(3, idKeg);
            } else {
                sql = "INSERT INTO kegiatan (id_kegiatan, target, catatan) VALUES (?,?,?)";
                pst = conn.prepareStatement(sql);
                pst.setInt(1, idKeg);
                pst.setInt(2, Integer.parseInt(txt_jmlTarget.getText()));
                pst.setString(3, txtCatatan.getText());
            }
            pst.execute();
            JOptionPane.showMessageDialog(this, "Data Target Kegiatan Berhasil Diproses!");
            loadData(); kosong();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Simpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        if (idTerpilih == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!");
            return;
        }
        try {
            String sql = "UPDATE kegiatan SET target=?, catatan=? WHERE id_kegiatan=?";
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(txt_jmlTarget.getText()));
            pst.setString(2, txtCatatan.getText());
            pst.setInt(3, idTerpilih);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data Target Kegiatan Berhasil Diupdate!");
            loadData(); kosong();
        } catch (Exception e) { 
            JOptionPane.showMessageDialog(this, "Error Edit: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        if (idTerpilih == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "Hapus target dari kegiatan ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (ok == 0) {
            try {
                PreparedStatement pst = Koneksi.getKoneksi().prepareStatement("DELETE FROM kegiatan WHERE id_kegiatan=?");
                pst.setInt(1, idTerpilih);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus!");
                loadData(); kosong();
            } catch (Exception e) { 
                JOptionPane.showMessageDialog(this, "Error Hapus: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihkanActionPerformed
        // TODO add your handling code here:
        kosong();
    }//GEN-LAST:event_btnBersihkanActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String key = txtCari.getText();
        Object[] Baris = {"ID Kegiatan", "Nama Kegiatan", "Deskripsi", "ID PJ", "Nama PJ", "Target", "Catatan"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(null, Baris);
        tabel_kegiatan.setModel(model);

        try {
            Connection conn = Koneksi.getKoneksi();
            String sql = "SELECT t.id_kegiatan, t.nama, t.deskripsi, t.id_petugas, p.nama AS nama_petugas, k.target, k.catatan "
                       + "FROM topik t INNER JOIN kegiatan k ON t.id_kegiatan = k.id_kegiatan "
                       + "JOIN petugas p ON t.id_petugas = p.id_petugas "
                       + "WHERE t.id_kegiatan LIKE ? OR t.nama LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + key + "%");
            pst.setString(2, "%" + key + "%");
            ResultSet res = pst.executeQuery();
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getInt("id_kegiatan"),
                    res.getString("nama"),
                    res.getString("deskripsi"),
                    res.getString("id_petugas"),
                    res.getString("nama_petugas"),
                    res.getString("target"),
                    res.getString("catatan")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void tabel_kegiatanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabel_kegiatanMouseClicked
        // TODO add your handling code here:
        int baris = tabel_kegiatan.getSelectedRow();
        if (baris != -1) {
            idTerpilih = Integer.parseInt(tabel_kegiatan.getValueAt(baris, 0).toString());
            txtIDKegiatan.setSelectedItem(tabel_kegiatan.getValueAt(baris, 0).toString());
            txtNamaKegiatan.setText(tabel_kegiatan.getValueAt(baris, 1).toString());
            txtDeskripsi.setText(tabel_kegiatan.getValueAt(baris, 2).toString());
            txtIDPJ.setText(tabel_kegiatan.getValueAt(baris, 3).toString());
            txtNamaPJ.setText(tabel_kegiatan.getValueAt(baris, 4).toString());
            
            txt_jmlTarget.setText(tabel_kegiatan.getValueAt(baris, 5).toString());
            txtCatatan.setText(tabel_kegiatan.getValueAt(baris, 6).toString());
        }
    }//GEN-LAST:event_tabel_kegiatanMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersihkan;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tabel_kegiatan;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextArea txtCatatan;
    private javax.swing.JTextArea txtDeskripsi;
    private javax.swing.JComboBox<String> txtIDKegiatan;
    private javax.swing.JTextField txtIDPJ;
    private javax.swing.JTextField txtNamaKegiatan;
    private javax.swing.JTextField txtNamaPJ;
    private javax.swing.JTextField txt_jmlTarget;
    // End of variables declaration//GEN-END:variables
}
