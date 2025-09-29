public class Emprunt {

    
    private String titre;
    private String date;
    
    public Emprunt(String titre, String date) {
        this.titre = titre;
        this.date = date;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Emprunt{" + "titre=" + titre + ", date=" + date + '}';
    }
    
    
}