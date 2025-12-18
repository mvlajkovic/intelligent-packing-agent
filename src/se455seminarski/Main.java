/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package se455seminarski;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Milica
 */
public class Main {

    static List<Kesa> kese = new ArrayList<>();
    static List<Proizvod> proizvodi = new ArrayList<>();
    static Proizvod folija = new Proizvod("zaštitna folija", 0.1, TipProizvoda.HEMIJA);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Kontrolna lista proizvoda
//        proizvodi.add(new Proizvod("lubenica", 8, TipProizvoda.PREHRAMBENI_PROIZVOD));
//        proizvodi.add(new Proizvod("deterdzent", 2.5, TipProizvoda.HEMIJA));
//        proizvodi.add(new Proizvod("pakovanje sapuna", 1, TipProizvoda.HEMIJA));
//        proizvodi.add(new Proizvod("smrznuto meso", 1, TipProizvoda.SMRZNUT_PROIZVOD));
//        proizvodi.add(new Proizvod("jabuke", 3, TipProizvoda.PREHRAMBENI_PROIZVOD));
//        proizvodi.add(new Proizvod("hleb", 1, TipProizvoda.PREHRAMBENI_PROIZVOD));
//        proizvodi.add(new Proizvod("prasak za pranje", 7, TipProizvoda.HEMIJA));
//        proizvodi.add(new Proizvod("sladoled", 2.5, TipProizvoda.SMRZNUT_PROIZVOD));
//        proizvodi.add(new Proizvod("smrnut pomfrit", 3, TipProizvoda.SMRZNUT_PROIZVOD));

        meni(); //unos proizvoda kroz konzolu
        
//        //kontrolni print proizvoda pre sortiranja
//        System.out.println("kontrolni print proizvoda pre sortiranja");
//        for (Proizvod p : proizvodi) {
//            System.out.println(p.toString());
//        }

        /*Ukoliko prvo sortiramo listu, u kesu će se ubaciti prvo najteži proizvod iz kategorije. Kako bi ovo funkcionisalo klasa Proizvodi implementira interfejs Comparable*/
        Collections.sort(proizvodi);

//        //kontrolni print proizvoda posle sortiranja
//        System.out.println("kontrolni print proizvoda posle sortiranja");
//        for (Proizvod p : proizvodi) {
//            System.out.println(p.toString());
//        }

        //pokreće se metoda koja će spakovati proizvode u kese
        kese.addAll(pakovanjeKesa(proizvodi));
        //štampanje rezultata pakovanja
        System.out.println("Proizvodi su spakovani.");
        System.out.println("Broj kesa: " + kese.size());
        System.out.println("Sastav kesa");
        for (Kesa s : kese) {
            System.out.println(s.toString());
        }

    }

    /**
     * Metod koji korisniku daje mogućnost da unese novi proizvod ili završi sa
     * unosom proizvoda. Ukoliko korisnik izabere opciju 1 pokreće se metod
     * unosProizvoda(). Ukoliko korisnik izabere opciju 0 završava se unos i
     * nastavlja se dalji tok programa Ukoliko korisnik unese bilo šta drugo
     * ponoviće se upit za unos opcije.
     */
    public static void meni() {
        Scanner scan = new Scanner(System.in);
        boolean bool = true;
        while (bool) {
            try {
                System.out.println("***************************************************************************************************************");
                System.out.println(" 1 - Unos proizvoda\n 0 - Exit");
                System.out.println("Izaberite opcije");
                String str = scan.nextLine();
                if (str == null || str.equals("")) {
                    throw new InvalidMenuOptionException("Izaberite ponuđenu opciju!");
                }
                int i = Integer.parseInt(str);
                switch (i) {
                    case 0:
                        bool = false;
                        break;
                    case 1:
                        proizvodi.add(unosProizvoda());
                        break;
                    default:
                        throw new InvalidMenuOptionException("Izaberite ponuđenu opciju!");
                }
            } catch (InvalidMenuOptionException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
                System.out.println("Izaberite ponuđenu opciju!");
            }
        }
    }

    /**
     * Metod koji omogućava korisniku da unese pojedinačan proizvod
     *
     * @return Proizvod
     */
    public static Proizvod unosProizvoda() {
        Scanner scan = new Scanner(System.in);
        Proizvod p = new Proizvod();
        boolean bool = true;
        while (bool) {
            try {
                System.out.println("***************************************************************************************************************");
                System.out.println("Unesite naziv proizvoda");
                String str = scan.nextLine();
                if (str == null || str.equals("")) {
                    throw new InvalidMenuOptionException("Nepravilan unos!");
                }
                p.setNaziv(str);
                System.out.println("Unesite tezinu proizvoda");
                str = scan.nextLine();
                if (str == null || str.equals("")) {
                    throw new InvalidMenuOptionException("Nepravilan unos!");
                }
                double t = Double.parseDouble(str);
                p.setTezina(t);
                System.out.println("Unesite tip proizvoda");
                System.out.println(" 1 - hemija \n 2 - prehrambeni proizvod \n 3 - smrznuti proizvod");
                str = scan.nextLine();
                if (str == null || str.equals("")) {
                    throw new InvalidMenuOptionException("Nepravilan unos!");
                }
                int i = Integer.parseInt(str);
                switch (i) {
                    case 1:
                        p.setTip(TipProizvoda.HEMIJA);
                        break;
                    case 2:
                        p.setTip(TipProizvoda.PREHRAMBENI_PROIZVOD);
                        break;
                    case 3:
                        p.setTip(TipProizvoda.SMRZNUT_PROIZVOD);
                        break;
                    default:
                        p.setTip(TipProizvoda.NEDEFINISANO);
                        break;
                }
                bool = false;
            } catch (InvalidMenuOptionException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
                System.out.println("Izaberite ponuđenu opciju!");
            }
        }
        return p;
    }

    /**
     * Metoda koja pakuje proizvode u kese.Metoda uzima prvi proizvod iz liste
     * pakuje ga u kesu i potom pronalazi ostale proizvode istog tipa koji mogu
     * da stanu u kesu. Ukoliko je ostalo proizvoda koji nisu spakovani ponovo
     * se poziva metoda
     *
     * @param pro lista proizvoda koje je potrebno spakovati u kese
     * @return Lista kesa sa spakovanim proizvodima
     */
    public static List<Kesa> pakovanjeKesa(List<Proizvod> pro) {
        List<Proizvod> temp = new ArrayList<>();
        List<Proizvod> leftover = new ArrayList<>();
        List<Kesa> ke = new ArrayList<>();
        Kesa k = new Kesa();
        //dodajemo prvi proizvod
        k.dodajProizvod(pro.get(0));
        temp = pro;
        temp.remove(0);
        for (Proizvod p : temp) {
            //za ovo napraviti switch petlju, a metoda da vraća tri vrednosti 1 - ok, 2-add folija, 0 go to leftover
            switch (odgovarajuciTip(k.getProizvodi().get(0).getTip(), p.getTip())) {
                case 1:
                    if (k.getKapacitet() >= p.getTezina()) {
                        k.dodajProizvod(p);
                    } else {
                        leftover.add(p);
                    }
                    break;
                case 2:
                    if (k.getKapacitet() >= (p.getTezina() + folija.getTezina())) {
                        k.dodajProizvod(p);
                        k.dodajProizvod(folija);
                    } else {
                        leftover.add(p);
                    }
                    break;
                case 0:
                    leftover.add(p);
                    break;
                default:
                    leftover.add(p);
                    break;
            }
        }
        ke.add(k);
        if (leftover.size() > 0) {
            ke.addAll(pakovanjeKesa(leftover));
        }
        return ke;
    }

    /**
     * Metod koji upoređuje dva proizvoda da li su odgovarajućeg tipa
     *
     * @param t1 tip prvog proizvoda
     * @param t2 tip drugog proizvoda
     * @return int 1 - ako je isti tip, 2 - ako je u pitanju kesa sa
     * prehrambenim proizvodima pa treba folija za smrznute proizvode, 0 - ako
     * se ne poklapaju
     */
    public static int odgovarajuciTip(TipProizvoda t1, TipProizvoda t2) {
        if (t1 == t2) {
            return 1;
        } else if (t1 == TipProizvoda.PREHRAMBENI_PROIZVOD && t2 == TipProizvoda.SMRZNUT_PROIZVOD) {
            return 2;
        } else {
            return 0;
        }
    }
}
