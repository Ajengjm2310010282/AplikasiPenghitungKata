
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class PenghitungKataFrame extends javax.swing.JFrame {

    private PenghitungKataHelper helper = new PenghitungKataHelper();

    public PenghitungKataFrame() {
        initComponents();
        setTitle("Aplikasi Penghitung Kata");
        txtAreaInput.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                MenghitungOtomatis();
            }

            public void removeUpdate(DocumentEvent e) {
                MenghitungOtomatis();
            }

            public void changedUpdate(DocumentEvent e) {
                MenghitungOtomatis();
            }
        });
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lbluJdul = new javax.swing.JLabel();
        lblInput = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblPerhitungan = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        panelKata = new javax.swing.JPanel();
        lblKata = new javax.swing.JLabel();
        lblOutputKata = new javax.swing.JLabel();
        panelKarakter = new javax.swing.JPanel();
        lblKarakter = new javax.swing.JLabel();
        lblOutputKarakter = new javax.swing.JLabel();
        panelParagraf = new javax.swing.JPanel();
        lblParagraf = new javax.swing.JLabel();
        lblOutputParagraf = new javax.swing.JLabel();
        panelKarakterNo = new javax.swing.JPanel();
        lblKarakterNo = new javax.swing.JLabel();
        lblOutputKarakterNo = new javax.swing.JLabel();
        PanelKalimat = new javax.swing.JPanel();
        lblKalimat = new javax.swing.JLabel();
        lblOutputKalimat = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        btHitung = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnSimpanFile = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaInput = new javax.swing.JTextArea();
        panelPencarian = new javax.swing.JPanel();
        lblPencarian = new javax.swing.JLabel();
        txtPencarian = new javax.swing.JTextField();
        btnCariKata = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        panelHasil = new javax.swing.JPanel();
        lblOutputPencarian = new javax.swing.JLabel();
        lblHasilPencarianKata = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(190, 223, 196));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(181, 201, 141));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lbluJdul.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lbluJdul.setForeground(new java.awt.Color(255, 255, 255));
        lbluJdul.setText("Aplikasi Penghitung Kata");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(329, 329, 329)
                .addComponent(lbluJdul)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbluJdul, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
        );

        lblInput.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        lblInput.setText("Input Teks :");

        jPanel3.setBackground(new java.awt.Color(175, 196, 124));

        lblPerhitungan.setFont(new java.awt.Font("JetBrains Mono NL ExtraBold", 1, 13)); // NOI18N
        lblPerhitungan.setForeground(new java.awt.Color(255, 255, 255));
        lblPerhitungan.setText("Hasil Perhitungan");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 168, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelKata.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));

        lblKata.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblKata.setText("KATA");

        lblOutputKata.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblOutputKata.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout panelKataLayout = new javax.swing.GroupLayout(panelKata);
        panelKata.setLayout(panelKataLayout);
        panelKataLayout.setHorizontalGroup(
            panelKataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKataLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(lblKata)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKataLayout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addComponent(lblOutputKata, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );
        panelKataLayout.setVerticalGroup(
            panelKataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKataLayout.createSequentialGroup()
                .addComponent(lblKata, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblOutputKata, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        panelKarakter.setPreferredSize(new java.awt.Dimension(173, 109));

        lblKarakter.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblKarakter.setText("KARAKTER (spasi)");

        lblOutputKarakter.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblOutputKarakter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout panelKarakterLayout = new javax.swing.GroupLayout(panelKarakter);
        panelKarakter.setLayout(panelKarakterLayout);
        panelKarakterLayout.setHorizontalGroup(
            panelKarakterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKarakterLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(panelKarakterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKarakter)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKarakterLayout.createSequentialGroup()
                        .addComponent(lblOutputKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        panelKarakterLayout.setVerticalGroup(
            panelKarakterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKarakterLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblKarakter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblOutputKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        panelParagraf.setPreferredSize(new java.awt.Dimension(173, 109));

        lblParagraf.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblParagraf.setText("PARAGRAF");

        lblOutputParagraf.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblOutputParagraf.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout panelParagrafLayout = new javax.swing.GroupLayout(panelParagraf);
        panelParagraf.setLayout(panelParagrafLayout);
        panelParagrafLayout.setHorizontalGroup(
            panelParagrafLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelParagrafLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(panelParagrafLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblOutputParagraf, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblParagraf))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        panelParagrafLayout.setVerticalGroup(
            panelParagrafLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelParagrafLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblParagraf)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblOutputParagraf, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        lblKarakterNo.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblKarakterNo.setText("KARAKTER (no spasi)");

        lblOutputKarakterNo.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblOutputKarakterNo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout panelKarakterNoLayout = new javax.swing.GroupLayout(panelKarakterNo);
        panelKarakterNo.setLayout(panelKarakterNoLayout);
        panelKarakterNoLayout.setHorizontalGroup(
            panelKarakterNoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKarakterNoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblKarakterNo)
                .addContainerGap(14, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKarakterNoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblOutputKarakterNo, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );
        panelKarakterNoLayout.setVerticalGroup(
            panelKarakterNoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKarakterNoLayout.createSequentialGroup()
                .addComponent(lblKarakterNo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblOutputKarakterNo, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
        );

        PanelKalimat.setPreferredSize(new java.awt.Dimension(173, 109));

        lblKalimat.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblKalimat.setText("KALIMAT");

        lblOutputKalimat.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblOutputKalimat.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout PanelKalimatLayout = new javax.swing.GroupLayout(PanelKalimat);
        PanelKalimat.setLayout(PanelKalimatLayout);
        PanelKalimatLayout.setHorizontalGroup(
            PanelKalimatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelKalimatLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(PanelKalimatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblOutputKalimat, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKalimat))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        PanelKalimatLayout.setVerticalGroup(
            PanelKalimatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelKalimatLayout.createSequentialGroup()
                .addComponent(lblKalimat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblOutputKalimat, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(panelKarakterNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblPerhitungan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PanelKalimat, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelParagraf, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelKata, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPerhitungan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelKata, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelKarakter, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(panelKarakterNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelParagraf, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PanelKalimat, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        jPanel9.setBackground(new java.awt.Color(230, 230, 250));

        btHitung.setBackground(new java.awt.Color(102, 174, 154));
        btHitung.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btHitung.setForeground(new java.awt.Color(255, 255, 255));
        btHitung.setText("Hitung");
        btHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btHitungActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(102, 174, 154));
        btnReset.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnReset.setForeground(new java.awt.Color(255, 255, 255));
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnSimpanFile.setBackground(new java.awt.Color(102, 174, 154));
        btnSimpanFile.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnSimpanFile.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanFile.setText("Simpan ke File");
        btnSimpanFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanFileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnSimpanFile, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpanFile, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );

        txtAreaInput.setColumns(20);
        txtAreaInput.setRows(5);
        jScrollPane1.setViewportView(txtAreaInput);

        panelPencarian.setBackground(new java.awt.Color(88, 165, 130));

        lblPencarian.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblPencarian.setText("Pencarian Kata");

        btnCariKata.setBackground(new java.awt.Color(153, 209, 149));
        btnCariKata.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnCariKata.setForeground(new java.awt.Color(51, 51, 51));
        btnCariKata.setText("Cari Kata");
        btnCariKata.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariKataActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelPencarianLayout = new javax.swing.GroupLayout(panelPencarian);
        panelPencarian.setLayout(panelPencarianLayout);
        panelPencarianLayout.setHorizontalGroup(
            panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPencarianLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(lblPencarian)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtPencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(btnCariKata)
                .addContainerGap())
        );
        panelPencarianLayout.setVerticalGroup(
            panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPencarianLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPencarianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPencarian)
                    .addGroup(panelPencarianLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(lblPencarian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(btnCariKata, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel4.setBackground(new java.awt.Color(230, 230, 250));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        panelHasil.setBackground(new java.awt.Color(175, 196, 124));

        lblOutputPencarian.setBackground(new java.awt.Color(255, 255, 255));
        lblOutputPencarian.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblOutputPencarian.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelHasilLayout = new javax.swing.GroupLayout(panelHasil);
        panelHasil.setLayout(panelHasilLayout);
        panelHasilLayout.setHorizontalGroup(
            panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelHasilLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblOutputPencarian, javax.swing.GroupLayout.DEFAULT_SIZE, 403, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelHasilLayout.setVerticalGroup(
            panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHasilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblOutputPencarian, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lblHasilPencarianKata.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblHasilPencarianKata.setText("Hasil Pencarian Kata ");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblHasilPencarianKata)
                .addGap(147, 147, 147))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelHasil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHasilPencarianKata)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelHasil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelPencarian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblInput)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 436, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(lblInput)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(panelPencarian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 585, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 18, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MenghitungOtomatis() {
        String teks = txtAreaInput.getText();
        lblOutputKata.setText(String.valueOf(helper.hitungKata(teks)));
        lblOutputKarakter.setText(String.valueOf(helper.hitungKarakterSpasi(teks)));
        lblOutputKarakterNo.setText(String.valueOf(helper.hitungKarakterNoSpasi(teks)));
        lblOutputParagraf.setText(String.valueOf(helper.hitungParagraf(teks)));
        lblOutputKalimat.setText(String.valueOf(helper.hitungKalimat(teks)));
    }

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        txtAreaInput.setText("");
        txtPencarian.setText("");
        lblOutputKata.setText("");
        lblOutputKarakter.setText("");
        lblOutputKarakterNo.setText("");
        lblOutputParagraf.setText("");
        lblOutputKalimat.setText("");
        lblOutputPencarian.setText("");
    }//GEN-LAST:event_btnResetActionPerformed

    private void btHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btHitungActionPerformed
    MenghitungOtomatis();
    }//GEN-LAST:event_btHitungActionPerformed

    private void btnCariKataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariKataActionPerformed
        String teks = txtAreaInput.getText();
        String cari = txtPencarian.getText();
        int hasil = helper.cariKemunculanKata(teks, cari);
        lblOutputPencarian.setText("Kata \"" + cari + "\" ditemukan sebanyak " + hasil + " kali.");
    }//GEN-LAST:event_btnCariKataActionPerformed

    private void btnSimpanFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanFileActionPerformed
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            String hasil = String.format(
                    "Kata: %s\nKarakter (spasi): %s\nKarakter (no spasi): %s\nParagraf: %s\nKalimat: %s",
                    lblOutputKata.getText(), lblOutputKarakter.getText(),
                    lblOutputKarakterNo.getText(), lblOutputParagraf.getText(), lblOutputKalimat.getText());
            try {
                helper.simpanKeFile(txtAreaInput.getText(), hasil, path);
                JOptionPane.showMessageDialog(this, "Berhasil disimpan!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnSimpanFileActionPerformed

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
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PenghitungKataFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PenghitungKataFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelKalimat;
    private javax.swing.JButton btHitung;
    private javax.swing.JButton btnCariKata;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpanFile;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHasilPencarianKata;
    private javax.swing.JLabel lblInput;
    private javax.swing.JLabel lblKalimat;
    private javax.swing.JLabel lblKarakter;
    private javax.swing.JLabel lblKarakterNo;
    private javax.swing.JLabel lblKata;
    private javax.swing.JLabel lblOutputKalimat;
    private javax.swing.JLabel lblOutputKarakter;
    private javax.swing.JLabel lblOutputKarakterNo;
    private javax.swing.JLabel lblOutputKata;
    private javax.swing.JLabel lblOutputParagraf;
    private javax.swing.JLabel lblOutputPencarian;
    private javax.swing.JLabel lblParagraf;
    private javax.swing.JLabel lblPencarian;
    private javax.swing.JLabel lblPerhitungan;
    private javax.swing.JLabel lbluJdul;
    private javax.swing.JPanel panelHasil;
    private javax.swing.JPanel panelKarakter;
    private javax.swing.JPanel panelKarakterNo;
    private javax.swing.JPanel panelKata;
    private javax.swing.JPanel panelParagraf;
    private javax.swing.JPanel panelPencarian;
    private javax.swing.JTextArea txtAreaInput;
    private javax.swing.JTextField txtPencarian;
    // End of variables declaration//GEN-END:variables
}
