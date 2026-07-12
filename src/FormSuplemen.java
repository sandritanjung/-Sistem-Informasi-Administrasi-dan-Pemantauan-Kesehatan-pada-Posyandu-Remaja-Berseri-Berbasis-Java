/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ASUS
 */
public class FormSuplemen extends javax.swing.JPanel {

    /**
     * Creates new form DataSuplemen
     */
    public FormSuplemen() {
        initComponents();
        loadComboPetugas(); 
        loadData();
        kosong();
    }
    
    // Variabel global untuk menyimpan ID integer suplemen yang dipilih saat klik tabel (mode edit/hapus)
    private int idTerpilih = 0;

    // Fungsi untuk generate ID integer otomatis di balik layar dengan penelusuran celah (gap)
    private int autonumber() {
        int idOtomatis = 1;
        try {
            Connection conn = Koneksi.getKoneksi();
            Statement stm = conn.createStatement();
            
            // Cek apakah ada nomor ID yang kosong di tengah setelah penghapusan data
            String sqlCelah = "SELECT t1.id_obat + 1 AS id_kosong "
                            + "FROM suplemen t1 "
                            + "LEFT JOIN suplemen t2 ON t1.id_obat + 1 = t2.id_obat "
                            + "WHERE t2.id_obat IS NULL "
                            + "ORDER BY t1.id_obat ASC LIMIT 1";
            
            ResultSet resCelah = stm.executeQuery(sqlCelah);
            
            if (resCelah.next()) {
                idOtomatis = resCelah.getInt("id_kosong");
            } else {
                // Jika urut, ambil MAX(id_obat) + 1
                ResultSet resMax = stm.executeQuery("SELECT MAX(id_obat) FROM suplemen");
                if (resMax.next()) {
                    idOtomatis = resMax.getInt(1) + 1;
                } else {
                    idOtomatis = 1;
                }
            }
        } catch (Exception e) {
            idOtomatis = 1;
        }
        return idOtomatis;
    }
    
    // Fungsi untuk mengisi Combo Box Petugas dari database
    private void loadComboPetugas() {
        txtIDPetugas.removeAllItems();
        txtIDPetugas.addItem("- Pilih ID Petugas -");
        try {
            Connection conn = Koneksi.getKoneksi();
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery("SELECT id_petugas FROM petugas");
            while (res.next()) {
                txtIDPetugas.addItem(res.getString("id_petugas"));
            }
        } catch (Exception e) {
            System.out.println("Gagal load combo: " + e.getMessage());
        }
    }

    // Fungsi untuk mengambil dan menampilkan Nama Petugas otomatis berdasarkan ID yang dipilih
    private void ambilDataPetugas() {
        if (txtIDPetugas.getSelectedItem() == null || txtIDPetugas.getSelectedIndex() == 0) {
            txtNamaPetugas.setText("");
            return;
        }
        try {
            Connection conn = Koneksi.getKoneksi();
            String idPetugas = txtIDPetugas.getSelectedItem().toString();
            String sql = "SELECT nama FROM petugas WHERE id_petugas='" + idPetugas + "'";
            ResultSet res = conn.createStatement().executeQuery(sql);
            if (res.next()) {
                txtNamaPetugas.setText(res.getString("nama") != null ? res.getString("nama") : "");
            }
        } catch (Exception e) {
            System.out.println("Error ambil data petugas: " + e.getMessage());
        }
    }

    private void loadData() {
        Object[] Baris = {"ID Obat", "Nama", "Kategori", "Jenis", "Stok", "ID Petugas"};
        DefaultTableModel model = new DefaultTableModel(null, Baris);
        tabel.setModel(model);

        try {
            Connection conn = Koneksi.getKoneksi();
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery("SELECT * FROM suplemen"); 
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getInt("id_obat"),
                    res.getString("nama_obat"),
                    res.getString("kategori"),
                    res.getString("jenis"),
                    res.getString("jml_stok"),
                    res.getString("id_petugas")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat: " + e.getMessage());
        }
    }

    private void kosong() {
        idTerpilih = 0;
        txtNama.setText("");
        txtjmlStok.setText("");
        if (txtKategori.getItemCount() > 0) txtKategori.setSelectedIndex(0);
        if (txtJenis.getItemCount() > 0) txtJenis.setSelectedIndex(0);
        if (txtIDPetugas.getItemCount() > 0) txtIDPetugas.setSelectedIndex(0);
        txtNamaPetugas.setText("");
        txtNama.requestFocus();
    }

    // --- (Bagian initComponents tetap sama, pastikan struktur Anda tidak berubah) ---
    // ... [Copy-paste bagian initComponents milik Anda di sini] ...
                            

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
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        txtjmlStok = new javax.swing.JTextField();
        txtKategori = new javax.swing.JComboBox<>();
        txtJenis = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();
        txtCari = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnBersihkan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnCari = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        txtIDPetugas = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtNamaPetugas = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1011, 575));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Data Suplemen");

        jLabel3.setText("Nama Obat");

        jLabel4.setText("Kategori");

        jLabel5.setText("Jenis");

        jLabel6.setText("Jumlah  Stock");

        jLabel7.setText("ID Petugas");

        txtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaActionPerformed(evt);
            }
        });

        txtjmlStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtjmlStokActionPerformed(evt);
            }
        });

        txtKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tabet Tambah Darah", "Vitamin", "Mineral", " " }));

        txtJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tablet", "Sirup", "Kapsul", " " }));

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
        jScrollPane1.setViewportView(tabel);

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });
        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnBersihkan.setText("Bersihkan");
        btnBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihkanActionPerformed(evt);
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

        txtIDPetugas.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                txtIDPetugasItemStateChanged(evt);
            }
        });

        jLabel8.setText("Nama Petugas");

        txtNamaPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaPetugasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(btnSimpan)
                                        .addGap(22, 22, 22))
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnEdit)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnHapus)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnBersihkan))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(17, 17, 17)
                                        .addComponent(txtNamaPetugas, javax.swing.GroupLayout.DEFAULT_SIZE, 229, Short.MAX_VALUE))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(17, 17, 17)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNama)
                                    .addComponent(txtKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtJenis, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtjmlStok)
                                    .addComponent(txtIDPetugas, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnKembali)
                        .addGap(46, 46, 46))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCari)
                        .addGap(100, 100, 100))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnKembali)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addGap(18, 18, 18)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtjmlStok, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIDPetugas, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaPetugas, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnBersihkan)
                            .addComponent(btnEdit)
                            .addComponent(btnHapus)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(138, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void txtjmlStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtjmlStokActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtjmlStokActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        try {
            int idBaru = autonumber(); // Generate ID integer otomatis di balik layar
            
            String sql = "INSERT INTO suplemen (id_obat, nama_obat, kategori, jenis, jml_stok, id_petugas) VALUES (?,?,?,?,?,?)";
            PreparedStatement pst = Koneksi.getKoneksi().prepareStatement(sql);
            pst.setInt(1, idBaru);
            pst.setString(2, txtNama.getText());
            pst.setString(3, txtKategori.getSelectedItem().toString());
            pst.setString(4, txtJenis.getSelectedItem().toString());
            pst.setString(5, txtjmlStok.getText());
            pst.setString(6, txtIDPetugas.getSelectedItem().toString());
            pst.execute();
            JOptionPane.showMessageDialog(this, "Data Berhasil Disimpan dengan ID: " + idBaru);
            loadData(); kosong();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Simpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihkanActionPerformed
        // TODO add your handling code here:
        kosong();
    }//GEN-LAST:event_btnBersihkanActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        if (idTerpilih == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!");
            return;
        }
        try {
            String sql = "UPDATE suplemen SET nama_obat=?, kategori=?, jenis=?, jml_stok=?, id_petugas=? WHERE id_obat=?";
            PreparedStatement pst = Koneksi.getKoneksi().prepareStatement(sql);
            pst.setString(1, txtNama.getText());
            pst.setString(2, txtKategori.getSelectedItem().toString());
            pst.setString(3, txtJenis.getSelectedItem().toString());
            pst.setString(4, txtjmlStok.getText());
            pst.setString(5, txtIDPetugas.getSelectedItem().toString());
            pst.setInt(6, idTerpilih); // Gunakan ID integer terpilih
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data Berhasil Diupdate!");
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
        int ok = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data suplemen ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == 0) {
            try {
                PreparedStatement pst = Koneksi.getKoneksi().prepareStatement("DELETE FROM suplemen WHERE id_obat=?");
                pst.setInt(1, idTerpilih);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus!");
                loadData(); kosong();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error Hapus: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String key = txtCari.getText();
        Object[] Baris = {"ID Obat", "Nama", "Kategori", "Jenis", "Stok", "ID Petugas"};
        DefaultTableModel model = new DefaultTableModel(null, Baris);
        tabel.setModel(model);

        try {
            PreparedStatement pst = Koneksi.getKoneksi().prepareStatement("SELECT * FROM suplemen WHERE id_obat LIKE ? OR nama_obat LIKE ?");
            pst.setString(1, "%" + key + "%");
            pst.setString(2, "%" + key + "%");
            ResultSet res = pst.executeQuery();
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getInt("id_obat"), 
                    res.getString("nama_obat"), 
                    res.getString("kategori"),
                    res.getString("jenis"), 
                    res.getString("jml_stok"), 
                    res.getString("id_petugas")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Pencarian gagal: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void tabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelMouseClicked
        // TODO add your handling code here:
        int baris = tabel.getSelectedRow();
        if (baris != -1) {
            idTerpilih = Integer.parseInt(tabel.getValueAt(baris, 0).toString()); // Simpan ID integer
            txtNama.setText(tabel.getValueAt(baris, 1).toString());
            txtKategori.setSelectedItem(tabel.getValueAt(baris, 2).toString());
            txtJenis.setSelectedItem(tabel.getValueAt(baris, 3).toString());
            txtjmlStok.setText(tabel.getValueAt(baris, 4).toString());
            txtIDPetugas.setSelectedItem(tabel.getValueAt(baris, 5).toString());
        }
    }//GEN-LAST:event_tabelMouseClicked

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyReleased
        // TODO add your handling code here:
        if (txtCari.getText().isEmpty()) {
            loadData();
        }
    }//GEN-LAST:event_txtCariKeyReleased

    private void txtNamaPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPetugasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPetugasActionPerformed

    private void txtIDPetugasItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_txtIDPetugasItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            ambilDataPetugas();
        }
    }//GEN-LAST:event_txtIDPetugasItemStateChanged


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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabel;
    private javax.swing.JTextField txtCari;
    private javax.swing.JComboBox<String> txtIDPetugas;
    private javax.swing.JComboBox<String> txtJenis;
    private javax.swing.JComboBox<String> txtKategori;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNamaPetugas;
    private javax.swing.JTextField txtjmlStok;
    // End of variables declaration//GEN-END:variables
}
