package it.edu.iisvolta;

public class Squadra {

    private String nome;
    private int punti;

    public Squadra(String nome) {
        this.nome = nome;
        punti = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getPunti() {
        return punti;
    }

    
    public void setPunti(int Punti) {
        if (Punti < 0) {
            System.out.println("Punti non validi");
        } else
            this.punti = Punti;
    }

    public String toString() {
        return nome + " (" + punti + " punti)";
    }
}