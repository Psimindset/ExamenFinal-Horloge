package modele;

import controleur.Observable;
import controleur.Observateur;
import java.util.Calendar;
import java.util.ArrayList;

public class Horloge implements Observable, Runnable {
    private Calendar cal;
    private String hour = "";
    private ArrayList<Observateur> observateurs;
    private Thread thread;

    public Horloge() {
        observateurs = new ArrayList<Observateur>();
    }

    public void start() {
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        while (true) {
            this.cal = Calendar.getInstance();
            this.hour =
                    // Les heures
                    this.cal.get(Calendar.HOUR_OF_DAY) + " : "
                            // Les minutes
                            + (this.cal.get(Calendar.MINUTE) < 10 ? "0" + this.cal.get(Calendar.MINUTE) : this.cal.get(Calendar.MINUTE)) + " : "
                            // Les secondes
                            + (this.cal.get(Calendar.SECOND) < 10 ? "0" + this.cal.get(Calendar.SECOND) : this.cal.get(Calendar.SECOND));

            updateObservateur();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // ajout d'observateur a la liste
    @Override
    public void addObservateur(Observateur obs) {
        this.observateurs.add(obs);
    }

    // notifier les observateurs
    @Override
    public void updateObservateur() {
        for (Observateur obs : observateurs) {
            obs.update(this.hour);
        }
    }

    // supprimer un observateur de la liste
    @Override
    public void delObservateur(Observateur obs) {
        this.observateurs.remove(obs);
    }
}