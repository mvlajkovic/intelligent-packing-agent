/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package se455seminarski;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Milica
 */
public class Kesa {
    private double kapacitet = 10;
    private List<Proizvod> proizvodi = new ArrayList<>();

    public Kesa() {
    }

    public double getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(double kapacitet) {
        this.kapacitet = kapacitet;
    }

    public List<Proizvod> getProizvodi() {
        return proizvodi;
    }

    public void setProizvodi(List<Proizvod> proizvodi) {
        this.proizvodi = proizvodi;
    }
    
    public String printProizvodi(List<Proizvod> proizvodi){
        String print = "";
        for (Proizvod proizvod : proizvodi) {
            print = print + proizvod.toString() + "\n";
        }
        return print;
    }
    
    public void dodajProizvod(Proizvod p){
        this.proizvodi.add(p);
        this.kapacitet = this.kapacitet - p.getTezina();
    }

    @Override
    public String toString() {
        return "Kesa{" + "preostali kapacitet=" + kapacitet + ", proizvodi: \n" + printProizvodi(proizvodi) + "\n}";
    }
    
    
}
