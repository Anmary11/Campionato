package it.edu.iisvolta;

import java.util.ArrayList;

public class Campionato {
    private String nome;
    private ArrayList<Squadra> elencoSquadre;
    private ArrayList<Partita> elencoPartite;

    public Campionato(String nome) {
        this.nome = nome;
        elencoSquadre = new ArrayList<>();
        elencoPartite = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Squadra> getElencoSquadre() {
        return elencoSquadre; // //////ARRAY VUOTO -> la lista è inizializzata nel costruttore
    }

    public ArrayList<Partita> getElencoPartite() {
        return elencoPartite;
    }

    public void generaCalendario() {
        // MODIFICA: uso indici per evitare di generare sia A vs B che B vs A (doppioni)
        for (int i = 0; i < elencoSquadre.size(); i++) {
            for (int j = i + 1; j < elencoSquadre.size(); j++) {
                Squadra s1 = elencoSquadre.get(i);
                Squadra s2 = elencoSquadre.get(j);
                elencoPartite.add(new Partita(s1, s2));
               
            }
        }
    }
}