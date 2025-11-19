package vue;


import modele.Horloge;



import controleur.Observateur;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class Fenetre extends JFrame implements Observateur {
    private JLabel label = new JLabel();
    private Horloge horloge;

    public Fenetre() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setSize(200, 80);

        Font police = new Font("DS-Digital", Font.TYPE1_FONT, 30);
        this.label.setFont(police);
        this.label.setHorizontalAlignment(JLabel.CENTER);
        this.label.setText("----");
        this.getContentPane().add(label, BorderLayout.CENTER);
    }


    @Override
    public void update(String hour) {
        this.label.setText(hour);
    }

    public void setHorloge(Horloge h) {
        this.horloge = h;
    }

    public Horloge getHorloge() {
        return this.horloge;
    }

    public static void main(String[] args) {
        Horloge h = new Horloge();
        Fenetre fen = new Fenetre();
        fen.setHorloge(h);

        h.addObservateur(fen);

        fen.setVisible(true);

        h.start();
    }
}