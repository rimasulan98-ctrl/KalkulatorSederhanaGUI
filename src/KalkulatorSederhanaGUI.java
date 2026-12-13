import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class KalkulatorSederhanaGUI implements ActionListener {

    private JFrame frame;
    private JTextField txtAngka1, txtAngka2;
    private JButton btnTambah, btnKurang;
    private JLabel lblHasil;

    public KalkulatorSederhanaGUI() {
        // 1. Top-level Container: JFrame dengan Layout ke-1 (BorderLayout)
        frame = new JFrame("Kalkulator Sederhana");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // 2. Intermediate Container 1: JPanel dengan Layout ke-2 (GridLayout)
        JPanel panelInput = new JPanel(new GridLayout(2, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        // 3. Atomic Components: JLabel, JTextField, JButton
        txtAngka1 = new JTextField(10);
        txtAngka2 = new JTextField(10);
        btnTambah = new JButton("+");
        btnKurang = new JButton("-");
        lblHasil = new JLabel("Hasil: -");
        lblHasil.setFont(new Font("SansSerif", Font.BOLD, 13));

        // 5. Event Listener (KeyAdapter untuk validasi angka positif/negatif & desimal)
        KeyAdapter angkaPositifNegatif = new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                JTextField sumber = (JTextField) e.getSource();
                char c = e.getKeyChar();
                String teksSekarang = sumber.getText();
                int posisiKursor = sumber.getCaretPosition();

                boolean boleh = Character.isDigit(c)
                        || (c == '.' && !teksSekarang.contains("."))
                        || (c == '-' && posisiKursor == 0 && !teksSekarang.contains("-"));

                if (!boleh) {
                    e.consume();
                }
            }
        };
        txtAngka1.addKeyListener(angkaPositifNegatif);
        txtAngka2.addKeyListener(angkaPositifNegatif);
        txtAngka1.addActionListener(e -> txtAngka2.requestFocus());

        // Event Listener (ActionListener untuk tombol)
        btnTambah.addActionListener(this);
        btnKurang.addActionListener(this);

        // Masukkan Atomic Components ke panelInput (Intermediate Container 1)
        panelInput.add(new JLabel("Angka 1:"));
        panelInput.add(txtAngka1);
        panelInput.add(new JLabel("Angka 2:"));
        panelInput.add(txtAngka2);

        // Intermediate Container 2: JPanel dengan Layout ke-3 (FlowLayout)
        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        panelAksi.add(btnTambah);
        panelAksi.add(btnKurang);
        panelAksi.add(lblHasil);

        // Gabungkan Intermediate Containers ke dalam Top-level Container
        frame.add(panelInput, BorderLayout.CENTER);
        frame.add(panelAksi, BorderLayout.SOUTH);

        frame.setSize(340, 170);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(txtAngka1.getText().trim());
            double b = Double.parseDouble(txtAngka2.getText().trim());
            double hasil = 0;

            if (e.getSource() == btnTambah) {
                hasil = a + b;
            } else if (e.getSource() == btnKurang) {
                hasil = a - b;
            }

            lblHasil.setText("Hasil: " + hasil);
        } catch (NumberFormatException ex) {
            lblHasil.setText("Hasil: -");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KalkulatorSederhanaGUI());
    }
}