package org.example;

import java.util.ArrayList;
import java.util.List;

public class HistoriaUsuario implements ItemTrabajo{
    private double tiempo;
    private List<ItemTrabajo> tareas = new ArrayList();

    public HistoriaUsuario (double tiempo){
        this.tiempo = tiempo;
    }

    public void agregarTareas(ItemTrabajo tarea){
        tareas.add(tarea);
    }

    @Override
    public double getTiempoEstimado(){
        double tiempoTareas = 0;
        for (ItemTrabajo tarea : tareas){
            tiempoTareas += tarea.getTiempoEstimado();
        }
        return tiempoTareas + this.tiempo;
    }

}
