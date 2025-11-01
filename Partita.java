package it.edu.iisvolta;

import java.util.Random;

public class Partita {
    private Squadra squadraCasa;
    private Squadra squadraFuori;
    private int golCasa;
    private int golFuori;

    public Partita(Squadra squadraCasa, Squadra squadraFuori) {
        this.squadraCasa = squadraCasa;
        this.squadraFuori = squadraFuori;
        golCasa = 0;
        golFuori = 0;
    }

    public int getGolCasa() {
        return golCasa;
    }

    public void setGolCasa(int golCasa) {
        if (golCasa < 0) {
            System.out.println("Nr. di gol non validi");
        } else
            this.golCasa = golCasa;
    }

    public int getGolFuori() {
        return golFuori;
    }

    public void setGolFuori(int golFuori) {
        if (golFuori < 0) {
            System.out.println("Nr. di gol non validi");
        } else
            this.golFuori = golFuori;
    }

    public Squadra getSquadraCasa() {
        return squadraCasa;
    }

    public Squadra getSquadraFuori() {
        return squadraFuori;
    }

    public void simulaPartita() {
        Random r = new Random();
        golCasa = r.nextInt(6);
        golFuori = r.nextInt(6);
        if (golCasa > golFuori) { // ha vinto la squadra di casa
            squadraCasa.setPunti(squadraCasa.getPunti() + 3);
        } else if (golCasa < golFuori) { // ha vinto la squadra fuori
            squadraFuori.setPunti(squadraFuori.getPunti() + 3);
        } else { // pareggio
            squadraCasa.setPunti(squadraCasa.getPunti() + 1);
            squadraFuori.setPunti(squadraFuori.getPunti() + 1);
        }
    }
}