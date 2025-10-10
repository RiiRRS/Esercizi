public class LampadinaIntelligente {
   private int potenza;
   private int qta;
   private String colore;
   private String nome;
   private boolean accesa ;

   public LampadinaIntelligente (int potenza){
      if (potenza<0)
         potenza=-potenza;
      this.potenza = potenza;
      this.nome="";
      this.qta=50;
      this.colore="bianco";
      this.accesa = false;
   }

   public int getPotenza() {
      return this.potenza;
   }
   public String getNome(){
      return this.nome;
   }
   public void setNome(String nome){
      this.nome=nome;
   }
   public String getColore(){
      return this.colore;
   }
   public void setColore(String colore) {
    this.colore=colore;
   }
   public  void accendi(){
      accesa=true;
   }
   public void spegni(){
      accesa=false;
   }
   public void aggiungi_qta(int qta){
      if (qta<100){
         qta+=10;
      }
   }
   public void sottrai_qta(int qta){
      if (qta>0){
         qta-=10;
      }
   }

   @Override
   public String toString(){
      return "nome"+nome+"colore"+colore+"illuminazione"+qta+"potenza"+potenza;
   }
}
