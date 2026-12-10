package com.example.szavazas;

public class Szavazat {
    String nev;
    String frakcio;
    int hely;
    boolean szavazott;

    public Szavazat(String nev, String frakcio, int hely, boolean szavazott) {
        this.nev = nev;
        this.frakcio = frakcio;
        this.hely = hely;
        this.szavazott = szavazott;
    }

    @Override
    public String toString() {
      return String.format("%s,%s,%d,%s", nev,frakcio,hely,szavazott ? "igen" : "nem");
    }
}
