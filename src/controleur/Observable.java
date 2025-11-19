package controleur;

public interface Observable
{
    public void addObservateur(Observateur obs);

    public void updateObservateur();

    void delObservateur(Observateur obs);
}
