public class Semaforo {
    private int colore; // 1=verde, 2=giallo, 3=rosso
    private boolean acceso;

    public Semaforo() {
        this.acceso = false;
        this.colore = 3; // default = rosso
    }

    public void Accendi() {
        this.acceso = true;
        this.colore = 1; // parte da verde all'accensione
    }

    public void Spegni() {
        this.acceso = false;
    }

    public void toggle() {
        if (acceso) {
            Spegni();
        } else {
            Accendi();
        }
    }

    public void avanza() {
        if (acceso) {
            colore++;
            if (colore > 3) {
                colore = 1;
            }
        }
    }

    public boolean isAcceso() {
        return this.acceso;
    }

    public String getColore() {
        switch (colore) {
            case 1:
                return "verde";
            case 2:
                return "giallo";
            case 3:
                return "rosso";
            default:
                return "spento";
        }
    }
    public void setColore(String colore) {
        if (!acceso) return;

        switch (colore.toLowerCase()) {
            case "verde":
                this.colore = 1;
                break;
            case "giallo":
                this.colore = 2;
                break;
            case "rosso":
                this.colore = 3;
                break;
            default:
                // colore non valido: ignora
                break;
        }
    }


    @Override
    public String toString() {
        if (acceso) {
            return "Il semaforo è acceso sul " + getColore();
        } else {
            return "Il semaforo è spento";
        }
    }
}
