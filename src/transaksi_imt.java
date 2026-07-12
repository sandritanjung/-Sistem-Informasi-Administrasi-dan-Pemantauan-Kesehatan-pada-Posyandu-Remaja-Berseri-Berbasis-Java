/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Hp
 */
public class transaksi_imt extends javax.swing.JPanel {

    private int idTerpilih = 0;
    
    /**
     * Creates new form transaksi_imt
     */
    public transaksi_imt() {
        initComponents();
        loadComboAnggota();
        loadTable();
        
        // Set field otomatis ke read-only
        txtNama.setEditable(false);
        txtUsia.setEditable(false);
        txtJK.setEditable(false);
        txtBB.setEditable(false);
        txtTB.setEditable(false);
        
        // Mendaftarkan itemListener untuk interaksi ComboBox ID Anggota secara real-time
        txtIDAnggota.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                txtIDAnggotaItemStateChanged(evt);
            }
        });
    }
    
    private void loadComboAnggota() {
        txtIDAnggota.removeAllItems();
        txtIDAnggota.addItem("- Pilih ID -");
        try {
            ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery("SELECT id FROM anggota ORDER BY id ASC");
            while (res.next()) {
                txtIDAnggota.addItem(res.getString("id"));
            }
        } catch (Exception e) {
            System.out.println("Gagal load combo anggota: " + e.getMessage());
        }
    }

    private void loadTable() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Anggota");
        model.addColumn("Lingkar Lengan");
        model.addColumn("Lingkar Kepala");
        model.addColumn("Tekanan Darah");
        model.addColumn("Tgl Pemeriksaan");
        model.addColumn("Hasil IMT");
        table.setModel(model);

        try {
            // Urutan SELECT disesuaikan agar rapi dan konsisten
            String sql = "SELECT id_anggota, lingkar_lengan_atas, lingkar_kepala, tekanan_darah, tgl_pemeriksaan, hasil_imt "
                       + "FROM trans_fisik_gizi ORDER BY tgl_pemeriksaan DESC";
            ResultSet res = Koneksi.getKoneksi().createStatement().executeQuery(sql);
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getInt("id_anggota"),          // Kolom 0: ID Anggota
                    res.getString("lingkar_lengan_atas"),// Kolom 1: Lingkar Lengan
                    res.getString("lingkar_kepala"),    // Kolom 2: Lingkar Kepala
                    res.getString("tekanan_darah"),     // Kolom 3: Tekanan Darah
                    res.getString("tgl_pemeriksaan"),   // Kolom 4: Tgl Pemeriksaan
                    res.getString("hasil_imt")          // Kolom 5: Hasil IMT
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load table: " + e.getMessage());
        }
    }
    
    private void kosong() {
        if (txtIDAnggota.getItemCount() > 0) txtIDAnggota.setSelectedIndex(0);
        txtNama.setText(""); 
        txtUsia.setText(""); 
        txtJK.setText("");
        txtBB.setText(""); 
        txtTB.setText(""); 
        txtLL.setText(""); 
        txtLK.setText(""); 
        txtTD.setText("");
        txtTglPemeriksaan.setDate(null);
        txtHIMT.setText("");
        txtHKet.setText("");
        idTerpilih = 0;
    }

    private void txtIDAnggotaItemStateChanged(java.awt.event.ItemEvent evt) {                                              
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            if (txtIDAnggota.getSelectedItem() == null || txtIDAnggota.getSelectedIndex() == 0) {
                txtNama.setText(""); txtUsia.setText(""); txtJK.setText("");
                txtBB.setText(""); txtTB.setText(""); txtLL.setText(""); 
                txtLK.setText(""); txtTD.setText(""); txtHIMT.setText("");
                txtHKet.setText(""); txtTglPemeriksaan.setDate(null);
                return;
            }
            try {
                Connection conn = Koneksi.getKoneksi();
                int selectedID = Integer.parseInt(txtIDAnggota.getSelectedItem().toString());
                
                String sqlAnggota = "SELECT a.nama, a.usia, a.jk, i.berat_badan, i.tinggi_badan "
                                  + "FROM anggota a LEFT JOIN imt i ON i.id_anggota = a.id "
                                  + "WHERE a.id = " + selectedID;
                ResultSet resAnggota = conn.createStatement().executeQuery(sqlAnggota);
                if (resAnggota.next()) {
                    txtNama.setText(resAnggota.getString("nama") != null ? resAnggota.getString("nama") : "");
                    txtUsia.setText(resAnggota.getString("usia") != null ? resAnggota.getString("usia") : "");
                    txtJK.setText(resAnggota.getString("jk") != null ? resAnggota.getString("jk") : "");
                    txtBB.setText(resAnggota.getString("berat_badan") != null ? resAnggota.getString("berat_badan") : "");
                    txtTB.setText(resAnggota.getString("tinggi_badan") != null ? resAnggota.getString("tinggi_badan") : "");
                } else {
                    txtNama.setText(""); txtUsia.setText(""); txtJK.setText(""); txtBB.setText(""); txtTB.setText("");
                }
                
                String sqlTrans = "SELECT lingkar_lengan_atas, lingkar_kepala, tekanan_darah, tgl_pemeriksaan, hasil_imt FROM trans_fisik_gizi WHERE id_anggota=" + selectedID;
                ResultSet resTrans = conn.createStatement().executeQuery(sqlTrans);
                if (resTrans.next()) {
                    txtLL.setText(resTrans.getString("lingkar_lengan_atas") != null ? resTrans.getString("lingkar_lengan_atas") : "");
                    txtLK.setText(resTrans.getString("lingkar_kepala") != null ? resTrans.getString("lingkar_kepala") : "");
                    txtTD.setText(resTrans.getString("tekanan_darah") != null ? resTrans.getString("tekanan_darah") : "");
                    txtHIMT.setText(resTrans.getString("hasil_imt") != null ? resTrans.getString("hasil_imt") : "");
                    try {
                        txtTglPemeriksaan.setDate(resTrans.getDate("tgl_pemeriksaan"));
                    } catch (Exception ex) {
                        txtTglPemeriksaan.setDate(null);
                    }
                } else {
                    txtLL.setText(""); txtLK.setText(""); txtTD.setText(""); txtHIMT.setText("");
                    txtTglPemeriksaan.setDate(null);
                }
            } catch (Exception e) { 
                System.out.println("Error select ID anggota: " + e.getMessage());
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
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtIDAnggota = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        txtUsia = new javax.swing.JTextField();
        txtLK = new javax.swing.JTextField();
        txtBB = new javax.swing.JTextField();
        txtTB = new javax.swing.JTextField();
        txtLL = new javax.swing.JTextField();
        txtTD = new javax.swing.JTextField();
        txtTglPemeriksaan = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersihkan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnCari = new javax.swing.JButton();
        jTextField2 = new javax.swing.JTextField();
        txtJK = new javax.swing.JTextField();
        btnKembali = new javax.swing.JButton();
        btnHitung = new javax.swing.JButton();
        txtHIMT = new javax.swing.JTextField();
        txtHKet = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1011, 575));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setText("Transaksi IMT");

        jLabel2.setText("ID ");

        jLabel3.setText("Nama");

        jLabel4.setText("Usia");

        jLabel5.setText("Jenis Kelamin");

        jLabel6.setText("Berat Badan");

        jLabel7.setText("Tinggi Badan");

        jLabel8.setText("Lingkar Lengan");

        jLabel9.setText("Lingkar Kepala");

        jLabel10.setText("Tekanan Darah");

        jLabel11.setText("Nilai IMT");

        txtTB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTBActionPerformed(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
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
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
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

        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        txtJK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJKActionPerformed(evt);
            }
        });

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        btnHitung.setText("Hitung");
        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungActionPerformed(evt);
            }
        });

        jLabel12.setText("Tanggal Pemeriksaan");

        jLabel13.setText("Keterangan");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(211, 211, 211)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnKembali)
                .addGap(334, 334, 334))
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(btnSimpan)
                .addGap(32, 32, 32)
                .addComponent(btnEdit)
                .addGap(35, 35, 35)
                .addComponent(btnHapus)
                .addGap(38, 38, 38)
                .addComponent(btnBersihkan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(83, 83, 83)
                                .addComponent(btnHitung))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(55, 55, 55)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(57, 57, 57)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(txtLL, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(188, 188, 188))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtTD)
                                            .addComponent(txtTglPemeriksaan, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(txtIDAnggota, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtJK, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(txtBB, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(30, 30, 30)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addComponent(jLabel9)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(txtLK, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(txtTB, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                                    .addComponent(txtNama, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtUsia, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(40, 40, 40))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(18, 18, 18)
                                .addComponent(txtHIMT, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(18, 18, 18)
                                .addComponent(txtHKet, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(24, 24, 24)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCari)
                        .addGap(16, 16, 16))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(295, 295, 295))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKembali))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtIDAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel3))
                                        .addGap(32, 32, 32))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtUsia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4)))
                                .addGap(7, 7, 7)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtJK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtBB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7)
                                    .addComponent(txtTB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtLL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtLK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtTD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtTglPemeriksaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addComponent(btnHitung)
                        .addGap(13, 13, 13)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txtHIMT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtHKet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13))
                        .addGap(23, 23, 23)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnBersihkan)
                    .addComponent(btnEdit)
                    .addComponent(btnHapus))
                .addGap(0, 117, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtJKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJKActionPerformed

    private void txtTBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTBActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        if (txtIDAnggota.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Silakan pilih ID Anggota terlebih dahulu!");
            return;
        }
        if (txtTglPemeriksaan.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Tanggal pemeriksaan belum diisi!");
            return;
        }
        
        try {
            Connection conn = Koneksi.getKoneksi();
            int idAng = Integer.parseInt(txtIDAnggota.getSelectedItem().toString());
            
            ResultSet rsCek = conn.createStatement().executeQuery("SELECT COUNT(*) AS total FROM trans_fisik_gizi WHERE id_anggota=" + idAng);
            rsCek.next();
            
            String sql;
            PreparedStatement pst;
            String tglStr = new SimpleDateFormat("yyyy-MM-dd").format(txtTglPemeriksaan.getDate());

            if (rsCek.getInt("total") > 0) {
                sql = "UPDATE trans_fisik_gizi SET lingkar_lengan_atas=?, lingkar_kepala=?, tekanan_darah=?, tgl_pemeriksaan=?, hasil_imt=? WHERE id_anggota=?";
                pst = conn.prepareStatement(sql);
                pst.setString(1, txtLL.getText());
                pst.setString(2, txtLK.getText());
                pst.setString(3, txtTD.getText());
                pst.setString(4, tglStr);
                pst.setString(5, txtHIMT.getText()); // Menyimpan nilai hasil IMT lengkap dengan %
                pst.setInt(6, idAng);
            } else {
                sql = "INSERT INTO trans_fisik_gizi (id_anggota, lingkar_lengan_atas, lingkar_kepala, tekanan_darah, tgl_pemeriksaan, hasil_imt) VALUES (?,?,?,?,?,?)";
                pst = conn.prepareStatement(sql);
                pst.setInt(1, idAng);
                pst.setString(2, txtLL.getText());
                pst.setString(3, txtLK.getText());
                pst.setString(4, txtTD.getText());
                pst.setString(5, tglStr);
                pst.setString(6, txtHIMT.getText()); // Menyimpan nilai hasil IMT lengkap dengan %
            }
            pst.execute();
            JOptionPane.showMessageDialog(this, "Data Transaksi IMT Berhasil Disimpan!");
            loadTable(); 
            kosong();
        } catch (Exception e) { 
            JOptionPane.showMessageDialog(this, "Error Simpan: " + e.getMessage()); 
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        if (txtIDAnggota.getSelectedIndex() == 0 && idTerpilih == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel atau pilih ID Anggota terlebih dahulu!");
            return;
        }
        try {
            Connection conn = Koneksi.getKoneksi();
            int idAng = idTerpilih != 0 ? idTerpilih : Integer.parseInt(txtIDAnggota.getSelectedItem().toString());
            String tglStr = txtTglPemeriksaan.getDate() != null ? new SimpleDateFormat("yyyy-MM-dd").format(txtTglPemeriksaan.getDate()) : "";

            String sql = "UPDATE trans_fisik_gizi SET lingkar_lengan_atas=?, lingkar_kepala=?, tekanan_darah=?, tgl_pemeriksaan=?, hasil_imt=? WHERE id_anggota=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtLL.getText());
            pst.setString(2, txtLK.getText());
            pst.setString(3, txtTD.getText());
            pst.setString(4, tglStr);
            pst.setString(5, txtHIMT.getText()); // Update nilai hasil IMT
            pst.setInt(6, idAng);
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data Berhasil Diupdate!");
            loadTable(); 
            kosong();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal Edit: " + e.getMessage());
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihkanActionPerformed
        // TODO add your handling code here:
        kosong();
    }//GEN-LAST:event_btnBersihkanActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        int targetHapus = idTerpilih;
        if (targetHapus == 0 && txtIDAnggota.getSelectedIndex() > 0) {
            targetHapus = Integer.parseInt(txtIDAnggota.getSelectedItem().toString());
        }
        
        if (targetHapus == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!");
            return;
        }
        
        int ok = JOptionPane.showConfirmDialog(this, "Hapus data transaksi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (ok == 0) {
            try {
                PreparedStatement pst = Koneksi.getKoneksi().prepareStatement("DELETE FROM trans_fisik_gizi WHERE id_anggota=?");
                pst.setInt(1, targetHapus);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus!");
                loadTable(); 
                kosong();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error Hapus: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String key = jTextField2.getText().trim();
        Object[] Baris = {"ID Anggota", "Lingkar Lengan", "Lingkar Kepala", "Tekanan Darah", "Tgl Pemeriksaan", "Hasil IMT"};
        DefaultTableModel model = new DefaultTableModel(null, Baris);
        table.setModel(model);

        try {
            Connection conn = Koneksi.getKoneksi();
            String sql = "SELECT t.id_anggota, t.lingkar_lengan_atas, t.lingkar_kepala, t.tekanan_darah, t.tgl_pemeriksaan, t.hasil_imt "
                       + "FROM trans_fisik_gizi t INNER JOIN anggota a ON t.id_anggota = a.id "
                       + "WHERE t.id_anggota LIKE ? OR a.nama LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + key + "%");
            pst.setString(2, "%" + key + "%");
            ResultSet res = pst.executeQuery();
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getInt("id_anggota"),
                    res.getString("lingkar_lengan_atas"),
                    res.getString("lingkar_kepala"),
                    res.getString("tekanan_darah"),
                    res.getString("tgl_pemeriksaan"),
                    res.getString("hasil_imt")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        // TODO add your handling code here:
        int baris = table.getSelectedRow();
        if (baris != -1) {
            idTerpilih = Integer.parseInt(table.getValueAt(baris, 0).toString());
            txtIDAnggota.setSelectedItem(table.getValueAt(baris, 0).toString());
            txtLL.setText(table.getValueAt(baris, 1) != null ? table.getValueAt(baris, 1).toString() : "");
            txtLK.setText(table.getValueAt(baris, 2) != null ? table.getValueAt(baris, 2).toString() : "");
            txtTD.setText(table.getValueAt(baris, 3) != null ? table.getValueAt(baris, 3).toString() : "");
            try {
                java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(table.getValueAt(baris, 4).toString());
                txtTglPemeriksaan.setDate(date);
            } catch (Exception e) {
                txtTglPemeriksaan.setDate(null);
            }
            txtHIMT.setText(table.getValueAt(baris, 5) != null ? table.getValueAt(baris, 5).toString() : "");
            btnHitungActionPerformed(null);
        }
    }//GEN-LAST:event_tableMouseClicked

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungActionPerformed
        // TODO add your handling code here:
        if (txtBB.getText().trim().isEmpty() || txtTB.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data Berat Badan dan Tinggi Badan belum lengkap!");
            return;
        }
        
        try {
            double beratBadan = Double.parseDouble(txtBB.getText().trim());
            double tinggiBadanCm = Double.parseDouble(txtTB.getText().trim());
            
            if (tinggiBadanCm <= 0 || beratBadan <= 0) {
                JOptionPane.showMessageDialog(this, "Nilai Berat Badan dan Tinggi Badan harus lebih dari 0!");
                return;
            }
            
            double tinggiBadanM = tinggiBadanCm / 100.0;
            
            // 1. Hitung nilai dasar IMT
            double nilaiIMT = beratBadan / (tinggiBadanM * tinggiBadanM);
            
            // 2. Hitung persentase ketercapaian terhadap nilai IMT ideal tengah (misal: 21.75 sebagai titik tengah normal 18.5 - 25.0)
            double imtIdealTengah = 21.75;
            double persentaseKesehatan = (nilaiIMT / imtIdealTengah) * 100.0;
            
            // Menampilkan persentase pada txtHIMT (misal: "95.65%")
            txtHIMT.setText(String.format("%.2f%%", persentaseKesehatan));
            
            // 3. Menentukan Keterangan Kesehatan / Status Gizi
            String statusGizi = "";
            if (nilaiIMT < 17.0) {
                statusGizi = "Kurus (Kekurangan Berat Badan Berat)";
            } else if (nilaiIMT >= 17.0 && nilaiIMT <= 18.4) {
                statusGizi = "Kurus (Kekurangan Berat Badan Ringan)";
            } else if (nilaiIMT >= 18.5 && nilaiIMT <= 25.0) {
                statusGizi = "Normal / Sehat (Ideal)";
            } else if (nilaiIMT >= 25.1 && nilaiIMT <= 27.0) {
                statusGizi = "Gemuk (Kelebihan Berat Badan Ringan)";
            } else {
                statusGizi = "Obesitas (Kelebihan Berat Badan Berat)";
            }
            
            // Menggabungkan dengan informasi penunjang pemeriksaan fisik lain (Tekanan Darah, Lingkar Lengan/Kepala)
            StringBuilder keterangan = new StringBuilder(statusGizi);
            if (!txtTD.getText().trim().isEmpty()) {
                keterangan.append(" | TD: ").append(txtTD.getText().trim());
            }
            if (!txtLL.getText().trim().isEmpty()) {
                keterangan.append(" | LLA: ").append(txtLL.getText().trim()).append("cm");
            }
            
            txtHKet.setText(keterangan.toString());
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Format angka pada Berat/Tinggi Badan tidak valid: " + e.getMessage());
        }
    }//GEN-LAST:event_btnHitungActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersihkan;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtBB;
    private javax.swing.JTextField txtHIMT;
    private javax.swing.JTextField txtHKet;
    private javax.swing.JComboBox<String> txtIDAnggota;
    private javax.swing.JTextField txtJK;
    private javax.swing.JTextField txtLK;
    private javax.swing.JTextField txtLL;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtTB;
    private javax.swing.JTextField txtTD;
    private com.toedter.calendar.JDateChooser txtTglPemeriksaan;
    private javax.swing.JTextField txtUsia;
    // End of variables declaration//GEN-END:variables
}
