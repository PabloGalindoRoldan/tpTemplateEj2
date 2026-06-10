package org.example;

public class Tarea implements ItemTrabajo{
    private double tiempo;

    public Tarea(double tiempo){
        this.tiempo = tiempo;
    }

    @Override
    public double getTiempoEstimado(){
        return this.tiempo;
    }
}
