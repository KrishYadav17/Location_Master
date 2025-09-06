package com.awzpact.locationmaster.UI;

import com.awzpact.db.ConnectionProvider;
import java.sql.*;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame {

    /**
     * Creates new form Login
     */
    public Login() {
        System.out.println(getClass().getResource("/com/awzpact/icons/Home-img.jpg"));
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblHead = new javax.swing.JLabel();
        lblUserName = new javax.swing.JLabel();
        lblPassword = new javax.swing.JLabel();
        tfUserName = new javax.swing.JTextField();
        btnLogin = new javax.swing.JButton();
        btnSignUP = new javax.swing.JButton();
        pfPassword = new javax.swing.JPasswordField();
        lblBg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblHead.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        lblHead.setForeground(new java.awt.Color(235, 217, 217));
        lblHead.setText("LOGIN PAGE");
        getContentPane().add(lblHead, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 60, -1, 16));

        lblUserName.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblUserName.setForeground(new java.awt.Color(255, 255, 255));
        lblUserName.setText("User Name");
        getContentPane().add(lblUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 210, 150, -1));

        lblPassword.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblPassword.setForeground(new java.awt.Color(255, 255, 255));
        lblPassword.setText("Password");
        getContentPane().add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 310, 150, -1));

        tfUserName.setBackground(new java.awt.Color(248, 239, 239));
        getContentPane().add(tfUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, 145, -1));

        btnLogin.setBackground(new java.awt.Color(0, 153, 153));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Login");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(402, 373, 90, 40));

        btnSignUP.setBackground(new java.awt.Color(0, 153, 153));
        btnSignUP.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSignUP.setForeground(new java.awt.Color(255, 255, 255));
        btnSignUP.setText("SignUp");
        btnSignUP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignUPActionPerformed(evt);
            }
        });
        getContentPane().add(btnSignUP, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 373, 90, 40));

        pfPassword.setBackground(new java.awt.Color(248, 239, 239));
        pfPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pfPasswordActionPerformed(evt);
            }
        });
        getContentPane().add(pfPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 310, 140, -1));

        lblBg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LoginBg.png"))); // NOI18N
        lblBg.setLabelFor(btnLogin);
        getContentPane().add(lblBg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents
private Home home;
    private void pfPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pfPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pfPasswordActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed

        String username = tfUserName.getText().trim();
        String password = String.valueOf(pfPassword.getPassword()).trim();

        // Empty check
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter both username and password.");
            return;
        }

        try {
            Connection con = ConnectionProvider.getCon();
            if (con == null) {
                JOptionPane.showMessageDialog(null, "Database connection failed!");
                return;
            }

            // Check if user exists
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM signup WHERE (email = ? OR phoneno = ? OR name = ?) AND password = ?"
            );
            ps.setString(1, username);
            ps.setString(2, username);
            ps.setString(3, username);
            ps.setString(4, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Valid login
                JOptionPane.showMessageDialog(null, "Login Successful!");
                if (home == null) {
                    home = new Home();
                    home.setVisible(true);
                    this.setVisible(false);
                }
            } else {
                // Invalid login
                JOptionPane.showMessageDialog(null, "Not registered or incorrect credentials!");
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }


    }//GEN-LAST:event_btnLoginActionPerformed
    private SignUpForm signup;
    private void btnSignUPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignUPActionPerformed
        if (signup == null) {
            signup = new SignUpForm();
            signup.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_btnSignUPActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnSignUP;
    private javax.swing.JLabel lblBg;
    private javax.swing.JLabel lblHead;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JPasswordField pfPassword;
    private javax.swing.JTextField tfUserName;
    // End of variables declaration//GEN-END:variables
}
