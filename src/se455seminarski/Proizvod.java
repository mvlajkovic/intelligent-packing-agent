/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package se455seminarski;

/**
 *
 * @author Milica
 */
public class Proizvod implements Comparable<Proizvod>{
    private String naziv = "";
    private TipProizvoda tip;
    private double tezina = 0;    
    
   public Proizvod(){
   }
   
   public Proizvod(String naziv, double tezina, TipProizvoda tip){
       this.naziv = naziv;
       this.tezina=tezina;
       this.tip=tip;
   }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }


    public double getTezina() {
        return tezina;
    }

    public void setTezina(double tezina) {
        this.tezina = tezina;
    }

    public TipProizvoda getTip() {
        return tip;
    }

    public void setTip(TipProizvoda tip) {
        this.tip = tip;
    }

    @Override
    public String toString() {
        return "Proizvod{" + "naziv=" + naziv + ", tip=" + tip + ", tezina=" + tezina + '}';
    }

    @Override
    public int compareTo(Proizvod p) {
        if(tezina == p.tezina){
            //ako su proizvodi iste težine, prvo idu prehrambeni, potom ostali
            if (tip == TipProizvoda.PREHRAMBENI_PROIZVOD)
                return -1;
            else
                return 0;
        }
        else if (tezina > p.tezina)
            return -1;
        else return 1;
    }

   
  
    
}
