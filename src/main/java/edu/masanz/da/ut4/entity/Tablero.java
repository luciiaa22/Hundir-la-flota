package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

public class Tablero {
    private int anchura;
    private int altura;
    private String nombreJugador;
    private Barco barco1;
    private Barco barco2;
    private Barco barco3;

    public Tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    //TODO 1: sePuedeColocar(barco): Verifica si un barco encaja dentro de las dimensiones del tablero, en cuyo caso devolverá true y en caso contrario, false...
    public boolean sePuedeColocar(Barco barco) {
        if (barco.getFila() < 0) {return false;}
        if (barco.getFila() == altura) {return false;}
        if (barco.getColumna() < 0) {return false;}
        if (barco.getColumna() == anchura) {return false;}
        if (barco.isVertical()) {
    //        if (barco.getFila() + barco.getLongitud())
        }
        return true;
    }


    //TODO 2: hayColision(barco1, barco2): Determina si dos barcos están colisionando entre sí, en cuyo caso devolverá true y en caso negativo, false.
}
