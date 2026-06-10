package org.example;

public class Spike implements ItemTrabajo{
    private double tiempo;

    public Spike(double tiempo){
        this.tiempo = tiempo;
    }

    @Override
    public double getTiempoEstimado(){
         return this.tiempo;
    }
}
