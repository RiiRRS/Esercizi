public class Incrocio {
   private Semaforo Nord;
   private Semaforo Sud;
   private Semaforo Ovest;
   private Semaforo Est;

    public Incrocio(){
    Nord= new Semaforo();
    Sud=  new Semaforo();
    Ovest=new Semaforo();
    Est=  new Semaforo();
    }
    public void Accendi(){
    Nord.Accendi();
    Sud.Accendi();
    Est.Accendi();
    Ovest.Accendi();
    for (int i = 0; i < 2; i++) {
            Nord.avanza();
            Sud.avanza();
        }
    }
    public void Spegni(){
        Nord.Spegni();
        Sud.Spegni();
        Est.Spegni();
        Ovest.Spegni();
    }
    public boolean isAcceso() {
        return Nord.isAcceso() || Sud.isAcceso() || Est.isAcceso() || Ovest.isAcceso();
    }
    public void Avanza(char p){
        if (!isAcceso()) return;
            p = Character.toUpperCase(p);
            switch (p){
                    case 'N':
                    if (!Nord.getColore().equals("rosso") && !Est.getColore().equals("verde") || !Ovest.getColore().equals("verde")) {
                        Nord.avanza();
                    }
                        break;
                    case 'S':
                        if (!Sud.getColore().equals("rosso")&& !Est.getColore().equals("verde") || !Ovest.getColore().equals("verde")) {
                            Nord.avanza();
                        }
                        break;
                        case 'E':
                            if (!Est.getColore().equals("rosso")&& !Sud.getColore().equals("verde") || !Nord.getColore().equals("verde")){
                            Est.avanza();
                            }
                            break;
                   case 'O':
                       if (!Ovest.getColore().equals("rosso")&& !Sud.getColore().equals("verde") || !Nord.getColore().equals("verde")) {
                           Ovest.avanza();
                       }
                       break;
                default:
                    break;
            }
    }
    public String getcolore(char p){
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
    private String coloreSimbolo(Semaforo s){
        switch (s.getColore()) {
            case "verde":
                return "V";
            case "giallo":
                return "G";
            case "rosso":
                return "R";
            default:
                return " ";
        }
    }

    @Override
    public String toString() {
        String ritorno = "";
        ritorno += "        |     N |\n" +
                "        |       |\n" +
                "        |" + coloreSimbolo(Nord)+ "      |\n" +
                "-------            -------\n" +
                "                   "+ coloreSimbolo(Ovest) + "       \n"+
                "E                      O\n"+
                "     " + coloreSimbolo(Est) + "                  \n" +
                "-------            -------\n" +
                "        |      " + coloreSimbolo(Sud)+ "|\n" +
                "        |       |\n" +
                "        |     S |\n";

        return ritorno;

    }











}
