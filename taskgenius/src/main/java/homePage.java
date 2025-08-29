import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JPanel;

public class homePage extends javax.swing.JFrame {

    
    
    private Connection conn;
    private String kullaniciAdi;

    
    /**
     * Creates new form homePage
     */
    public homePage(String kullaniciAdı) {
        initComponents();
        lblUser.setText(kullaniciAdı);
        this.kullaniciAdi = kullaniciAdı;
        

        // Veritabanına bağlanma işlemini constructor içerisinde yapabilirsiniz
        String url = "jdbc:mysql://localhost:3306/taskGenius";
        String kullaniciAdi = "root";
        String parola = "kbuuGEfk4";

        try {
            conn = DriverManager.getConnection(url, kullaniciAdi, parola);
            System.out.println("Veritabanı bağlantısı başarılı bir şekilde sağlandı");
        } catch (SQLException e) {
            System.out.println("Bağlantı hatası");
            e.printStackTrace();
        }

        // Projeleri veritabanından almak için metodu çağırabilirsiniz
        getProjectsFromDatabase();
    }
    
    
private void getProjectsFromDatabase() {
    try {
        // Kullanıcının ID'sini users tablosundan bulun
        String userIdQuery = "SELECT user_id FROM users WHERE Name='" + this.kullaniciAdi + "'";
        Statement userIdStmt = conn.createStatement();
        ResultSet userIdRs = userIdStmt.executeQuery(userIdQuery);

        if (userIdRs.next()) {
            int userId = userIdRs.getInt("user_id");
            
            // Kullanıcının projelerine erişmek için project_users tablosunu kullanın
            String projectQuery = "SELECT p.project_id, p.Name, p.Status, p.end_date FROM projects p "
                    + "INNER JOIN project_users pu ON p.project_id = pu.project_id "
                    + "WHERE pu.user_id = " + userId;
            Statement projectStmt = conn.createStatement();
            ResultSet projectRs = projectStmt.executeQuery(projectQuery);

            // Projelerin olduğu paneli yeniden oluşturun ve düzenleyin
            pnlProjects.removeAll();
            pnlProjects.setLayout(new GridLayout(0, 5, 10, 10)); // 5 sütunlu GridLayout, 10 birimlik yatay ve dikey boşluklar

            int count = 0; // Her bir proje paneli oluşturulduğunda sayacı artırarak yeni satıra geçilecek

            while (projectRs.next()) {
                int projectId = projectRs.getInt("project_id");
                String projeAdi = projectRs.getString("Name");
                String projeDurumu = projectRs.getString("Status");
                String sonTarih = projectRs.getString("end_date");
               

                // Yeni bir proje paneli oluşturup projeler paneline ekleyin
                JPanel projePaneli = createProjectPanel(projeAdi, projeDurumu, sonTarih);
                projePaneli.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        dispose(); // Formu kapat
                        new projectPage(kullaniciAdi, projeAdi).setVisible(true);
                        projectPage projectPageFrame = new projectPage(kullaniciAdi, projeAdi);
                        projectPageFrame.setVisible(true);
                    }
                });
                pnlProjects.add(projePaneli);
                count++;

                // Her 5 panelde bir yeni satıra geçmek için
                if (count % 5 == 0) {
                    pnlProjects.add(Box.createVerticalStrut(10)); // Yeni satır için boşluk ekle
                }
            }
            
            
            
            // Proje paneline "+" butonunu ekle
            if (count % 5 != 0) {
                JPanel emptyPanel = new JPanel();
                emptyPanel.setOpaque(false);
                pnlProjects.add(emptyPanel);

                
                
                
            }

            projectRs.close();
            projectStmt.close();
        }

        userIdRs.close();
        userIdStmt.close();

        // Projelerin güncellenmesini sağlamak için pnlProjects panelini yeniden çizdirin
        pnlProjects.revalidate();
        pnlProjects.repaint();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}



private JPanel createProjectPanel(String projeAdi, String projeDurumu, String sonTarih) {
    // Proje panelini oluşturun ve istediğiniz düzenlemeleri yapın
    JPanel projePaneli = new JPanel();
    projePaneli.setLayout(new GridLayout(3, 1)); // 3 satırlı bir GridLayout

    // Proje adını ve durumunu gösteren etiketleri oluşturun
    javax.swing.JLabel lblProjeAdi = new javax.swing.JLabel();
    lblProjeAdi.setText("Proje Adı: " + projeAdi);
    lblProjeAdi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); // Etiketi yatayda ortala

    javax.swing.JLabel lblProjeDurumu = new javax.swing.JLabel();
    lblProjeDurumu.setText("Proje Durumu: " + projeDurumu);
    lblProjeDurumu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); // Etiketi yatayda ortala

    javax.swing.JLabel lblSonTarih = new javax.swing.JLabel();
    lblSonTarih.setText("Proje Bitiş Tarihi: " + sonTarih);
    lblSonTarih.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); // Etiketi yatayda ortala

    projePaneli.add(lblProjeAdi);
    projePaneli.add(lblProjeDurumu);
    projePaneli.add(lblSonTarih);

    // Dikey hizalamayı merkeze al
    projePaneli.setAlignmentY(javax.swing.SwingConstants.CENTER);

    // Duruma göre arka plan rengini ayarlayın
    if (projeDurumu.equals("Tamamlandı")) {
        projePaneli.setBackground(Color.green);
    } else if (projeDurumu.equals("Devam Ediyor")) {
        projePaneli.setBackground(Color.yellow);
    } else {
        projePaneli.setBackground(Color.red);
    }
    


    return projePaneli;
}
    
 private void formMouseClicked(java.awt.event.MouseEvent evt) {
        this.dispose(); // Formu kapat
    }
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnHomePage = new javax.swing.JButton();
        btnNotifications = new javax.swing.JButton();
        btnAbout = new javax.swing.JButton();
        btnNewP = new javax.swing.JButton();
        scrllpnProjects = new javax.swing.JScrollPane();
        pnlProjects = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnHomePage.setBackground(new java.awt.Color(102, 102, 102));
        btnHomePage.setForeground(new java.awt.Color(255, 255, 255));
        btnHomePage.setText("Anasayfa");
        btnHomePage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomePageActionPerformed(evt);
            }
        });

        btnNotifications.setBackground(new java.awt.Color(102, 102, 102));
        btnNotifications.setForeground(new java.awt.Color(255, 255, 255));
        btnNotifications.setText("Bildirimler");
        btnNotifications.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNotificationsActionPerformed(evt);
            }
        });

        btnAbout.setBackground(new java.awt.Color(102, 102, 102));
        btnAbout.setForeground(new java.awt.Color(255, 255, 255));
        btnAbout.setText("Hakkında");
        btnAbout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAboutActionPerformed(evt);
            }
        });

        btnNewP.setBackground(new java.awt.Color(102, 102, 102));
        btnNewP.setForeground(new java.awt.Color(255, 255, 255));
        btnNewP.setText("Yeni Proje Ekle");
        btnNewP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewPActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlProjectsLayout = new javax.swing.GroupLayout(pnlProjects);
        pnlProjects.setLayout(pnlProjectsLayout);
        pnlProjectsLayout.setHorizontalGroup(
            pnlProjectsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1139, Short.MAX_VALUE)
        );
        pnlProjectsLayout.setVerticalGroup(
            pnlProjectsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 677, Short.MAX_VALUE)
        );

        scrllpnProjects.setViewportView(pnlProjects);

        lblUser.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(scrllpnProjects, javax.swing.GroupLayout.PREFERRED_SIZE, 1141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblUser, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 297, Short.MAX_VALUE)
                        .addComponent(btnHomePage)
                        .addGap(34, 34, 34)
                        .addComponent(btnNotifications)
                        .addGap(30, 30, 30)
                        .addComponent(btnAbout)
                        .addGap(28, 28, 28)
                        .addComponent(btnNewP)
                        .addGap(47, 47, 47))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnHomePage)
                            .addComponent(btnNotifications)
                            .addComponent(btnAbout)
                            .addComponent(btnNewP)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblUser, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(32, 32, 32)
                .addComponent(scrllpnProjects, javax.swing.GroupLayout.PREFERRED_SIZE, 679, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomePageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomePageActionPerformed
        this.dispose();
        homePage homePageFrame = new homePage(kullaniciAdi);
        homePageFrame.setVisible(true);
    }//GEN-LAST:event_btnHomePageActionPerformed

    private void btnNotificationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotificationsActionPerformed
        this.dispose();
        notificationsPage notificationsPageFrame = new notificationsPage(kullaniciAdi);
        notificationsPageFrame.setVisible(true);
    }//GEN-LAST:event_btnNotificationsActionPerformed

    private void btnAboutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAboutActionPerformed
        this.dispose();
        aboutPage aboutPageFrame = new aboutPage(kullaniciAdi);
        aboutPageFrame.setVisible(true);
    }//GEN-LAST:event_btnAboutActionPerformed

    private void btnNewPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewPActionPerformed
        dispose(); // Formu kapat
        new newProjectPage(kullaniciAdi).setVisible(true);
        newProjectPage newProjectPageFrame = new newProjectPage(kullaniciAdi);
        newProjectPageFrame.setVisible(true);
        
    }//GEN-LAST:event_btnNewPActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new homePage("kullaniciAdi").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbout;
    private javax.swing.JButton btnHomePage;
    private javax.swing.JButton btnNewP;
    private javax.swing.JButton btnNotifications;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlProjects;
    private javax.swing.JScrollPane scrllpnProjects;
    // End of variables declaration//GEN-END:variables
}
