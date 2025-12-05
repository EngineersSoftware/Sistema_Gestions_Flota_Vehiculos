package com.flota.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.flota.model.Vehicle;

/**
 * Clase GestorFlota (Capa de Servicio o Business Logic).
 * Encargada de manejar la colección de vehículos y las operaciones a nivel de flota.
 * Sigue el principio de Responsabilidad Única (SRP) al separar la lógica de negocio de la Interfaz de Usuario.
 * Contiene el ArrayList<Vehiculo> que simula la base de datos de la flota.
 */
public class GestorFlota {
     // La colección principal que almacena todos los objetos Vehiculo
    private List<Vehicle> fleet;

    /**
     * Constructor que inicializa la colección principal.
     */
    public GestorFlota() {
        this.fleet = new ArrayList<>();
        // Inicializar con datos de prueba para facilitar la demostración
        initializeData(); 
    }

    /**
     * Inicializa la flota con algunos datos de ejemplo al iniciar la aplicación.
     */
    private void initializeData() {
        // Datos de prueba para el primer vehículo
        Vehicle v1 = new Vehicle("ABC-123", "Toyota Hilux 2020", 85000);
        v1.addCost(1200.50);
        v1.addCost(350.00);
        
        // Datos de prueba para el segundo vehículo
        Vehicle v2 = new Vehicle("XYZ-987", "Nissan Frontier 2018", 140000);
        v2.addCost(500.00);
        v2.addCost(2100.75);
        v2.addCost(450.00);

        fleet.add(v1);
        fleet.add(v2);
    }

    /**
     * Agrega un nuevo objeto Vehiculo a la colección de la flota.
     * @param vehiculo El objeto Vehiculo a agregar.
     */
    public void addVehicle(Vehicle vehiculo) {
        this.fleet.add(vehiculo);
    }

    /**
     * Busca un vehículo por su placa (identificador único).
     * Utiliza la funcionalidad de Streams y Optional para un manejo profesional del resultado.
     * @param plate La placa a buscar.
     * @return Un Optional que contiene el objeto Vehiculo si se encuentra, o un Optional vacío si no existe.
     */
    public Optional<Vehicle> findVehicleByPlate(String plate) {
        return fleet.stream()
                    .filter(v -> v.getPlaque().equalsIgnoreCase(plate.trim()))
                    .findFirst();
    }

    /**
     * Calcula el costo total de mantenimiento acumulado de toda la flota.
     * Itera sobre todos los vehículos y suma sus costos totales.
     * @return El costo total acumulado.
     */
    public double calculateTotalFleetMaintenanceCost() {
        // Usa mapToDouble y sum para un cálculo eficiente
        return fleet.stream()
                    .mapToDouble(Vehicle::calculateCostTotal)
                    .sum();
    }

    /**
     * Calcula el costo promedio de mantenimiento por vehículo en la flota.
     * Es una métrica de eficiencia unitaria.
     * @return El costo promedio, o 0.0 si la flota está vacía.
     */
    public double calculateAverageCostPerVehicle() {
        if (fleet.isEmpty()) {
            return 0.0;
        }
        return calculateTotalFleetMaintenanceCost() / fleet.size();
    }

    /**
     * Devuelve la lista completa de vehículos, permitiendo la visualización por parte de la UI.
     * @return Lista de Vehiculos.
     */
    public List<Vehicle> getFleet() {
        return fleet;
    }
}
