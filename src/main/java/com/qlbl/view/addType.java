package com.qlbl.view;

import com.qlbl.dao.SanPhamDAO;
import com.qlbl.model.SanPham;
import javax.swing.*;
import java.awt.*;

public class addType extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(addType.class.getName());
    private SanPhamDAO sanPhamDAO = new SanPhamDAO();
    private boolean saved = false;
    
    private JTextField txtTenSP;
    private JTextField txtMoTa;
    private JTextField txtGia;
    private JTextField txtSoLuong;
    private JButton btnLuu;
    private JButton btnHuy;

    public addType(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setModal(true);
        setTitle("Thêm sản phẩm mới");
        setupCustomUI();
        setSize(450, 300);
        setLocationRelativeTo(parent);
    }

    public boolean isSaved() {
        return saved;
    }
    
    private void setupCustomUI() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("THÊM SẢN PHẨM MỚI");
        titleLabel.setFont(new Font("Liberation Sans", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Tên sản phẩm:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtTenSP = new JTextField(20);
        formPanel.add(txtTenSP, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Mô tả:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtMoTa = new JTextField(20);
        formPanel.add(txtMoTa, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Giá:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtGia = new JTextField(20);
        formPanel.add(txtGia, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(new JLabel("Số lượng:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtSoLuong = new JTextField(20);
        formPanel.add(txtSoLuong, gbc);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnLuu = new JButton("Lưu");
        btnHuy = new JButton("Hủy");
        
        btnLuu.addActionListener(e -> saveProduct());
        btnHuy.addActionListener(e -> dispose());
        
        buttonPanel.add(btnLuu);
        buttonPanel.add(btnHuy);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    private void saveProduct() {
        try {
            String tenSP = txtTenSP.getText().trim();
            String moTa = txtMoTa.getText().trim();
            String giaStr = txtGia.getText().trim();
            String soLuongStr = txtSoLuong.getText().trim();
            
            if (tenSP.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (moTa.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập mô tả!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (giaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập giá!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (soLuongStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập số lượng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            float gia = Float.parseFloat(giaStr);
            int soLuong = Integer.parseInt(soLuongStr);
            
            // Tạo đối tượng SanPham
            SanPham sp = new SanPham(0, tenSP, moTa, gia, soLuong);
            
            if (sanPhamDAO.insertProduct(sp)) {
                JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                saved = true;
                dispose(); // Đóng form sau khi lưu thành công
            } else {
                JOptionPane.showMessageDialog(this, "Thêm sản phẩm thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá và số lượng phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            addType dialog = new addType(new javax.swing.JFrame(), true);
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
