package com.flota.model;

import java.io.Serializable; // Implementacion para futura persistencia
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa la entidad Vehiculo.
 * Demuestra el principio de Agregación al contener una lista de costos.
 */
public class Vehicle implements Serializable {
    private String plaque;
    private String model;
    private int mileage;
    private List<Double> costsMaintenance;

    /**
     * Constructor principal para crear un nuevo Vehiculo.
     * 
     * @param plaque  Identificador único del vehiculo.
     * @param model   Marca y modelo.
     * @param mileage kilometraje actual.
     */
    public Vehicle (String plaque, String model, int mileage){
        this.plaque = plaque;
        this.model = model;
        this.mileage = mileage;
        this.costsMaintenance = new ArrayList<>();
    }

    // ---- Métodos de Acceso (Getters y Setters) ----

    public String getPlaque() {
        return plaque;
    }

    public String getModel() {
        return model;
    }

    public int getMileage() {
        return mileage;
    }

    public List<Double> getCostsMaintenance() {
        return costsMaintenance;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    // ---- Lógica de Negocio Inherente a la Entidad ----

    /**
     * Agrega un nuevo costo de mantenimiento a la lista de vehiculo.
     * @param cost El monto del servicio o reparación.
     */
    public void addCost(double cost){
        // Validación interna simple, aunque la principal debe estar en la capa de interfaz
        if (cost > 0) {
            this.costsMaintenance.add(cost);
        }
    }

    /**
     * Calcula el costo inicial total acoumulado de mantenimiento para este vehiculo.
     * @return La suma total de todos los costos de mantenimiento.
     */
    public double calculateCostTotal(){
        double total = 0.0;
        for (Double cost : costsMaintenance) {
            total += cost;
        }
        return total;
    }
}
