public class Incrocio {
    private Semaforo Nord;
    private Semaforo Sud;
    private Semaforo Est;
    private Semaforo Ovest;

    public Incrocio() {
        Nord = new Semaforo();
        Sud = new Semaforo();
        Est = new Semaforo();
        Ovest = new Semaforo();
    }

    public void Accendi() {
        // Direzione Nord-Sud = ROSSO
        Nord.Accendi();
        Nord.setColore("rosso");
        Sud.Accendi();
        Sud.setColore("rosso");

        // Direzione Est-Ovest = VERDE
        Est.Accendi();
        Est.setColore("verde");
        Ovest.Accendi();
        Ovest.setColore("verde");
    }

    public void Spegni() {
        Nord.Spegni();
        Sud.Spegni();
        Est.Spegni();
        Ovest.Spegni();
    }

    public boolean isAcceso() {
        return Nord.isAcceso() || Sud.isAcceso() || Est.isAcceso() || Ovest.isAcceso();
    }

    public void Avanza(char p) {
        if (!isAcceso()) return;

        p = Character.toUpperCase(p);

        switch (p) {
            case 'N':
                if (!Est.getColore().equals("verde") && !Ovest.getColore().equals("verde")) {
                    Nord.avanza();
                }
                break;
            case 'S':
                if (!Est.getColore().equals("verde") && !Ovest.getColore().equals("verde")) {
                    Sud.avanza();
                }
                break;
            case 'E':
                if (!Nord.getColore().equals("verde") && !Sud.getColore().equals("verde")) {
                    Est.avanza();
                }
                break;
            case 'O':
                if (!Nord.getColore().equals("verde") && !Sud.getColore().equals("verde")) {
                    Ovest.avanza();
                }
                break;
            default:
                // valore non valido, non fare nulla
                break;
        }
    }

    public String getcolore(char p) {
        if (!isAcceso()) return "";

        p = Character.toUpperCase(p);

        switch (p) {
            case 'N': return Nord.getColore();
            case 'S': return Sud.getColore();
            case 'E': return Est.getColore();
            case 'O': return Ovest.getColore();
            default: return "";
        }
    }

    private String coloreSimbolo(Semaforo s) {
        switch (s.getColore()) {
            case "verde": return "V";
            case "giallo": return "G";
            case "rosso": return "R";
            default: return " ";
        }
    }

    @Override
    public String toString() {
        return "        |     N |\n" +
                "        |       |\n" +
                "        |   " + coloreSimbolo(Nord) + "   |\n" +
                "-------        -------\n" +
                "   " + coloreSimbolo(Ovest) + "              " + coloreSimbolo(Est) + "\n" +
                "E                      O\n" +
                "-------        -------\n" +
                "        |   " + coloreSimbolo(Sud) + "   |\n" +
                "        |       |\n" +
                "        |     S |\n";
    }
}
