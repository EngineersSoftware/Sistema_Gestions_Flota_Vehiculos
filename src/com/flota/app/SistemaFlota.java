package com.flota.app;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.flota.model.Vehicle;
import com.flota.service.GestorFlota;

/**
 * Clase principal del Sistema de Gestión de Flota (Capa de Interfaz / UI).
 * Contiene el método main y se encarga de la interacción con el usuario,
 * la validación de entradas y la orquestación del flujo del programa.
 */
public class SistemaFlota {

    private GestorFlota gestor;
    private Scanner scanner;

    // Formato monetario profesional (Requisito 4.4: %,.2f para separador de miles y
    // dos decimales)
    private static final String FORMATO_MONEDA = "%,.2f";

    public SistemaFlota() {
        this.gestor = new GestorFlota();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        SistemaFlota app = new SistemaFlota();
        app.iniciarAplicacion();
    }

    /**
     * Inicia el ciclo principal de la aplicación mostrando el menú.
     */
    public void iniciarAplicacion() {
        int opcion = -1;
        mostrarBienvenida();

        while (opcion != 0) {
            mostrarMenu();
            try {
                // Manejo de la InputMismatchException (Requisito 4.3)
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir nueva línea después del entero

                switch (opcion) {
                    case 1:
                        registrarNuevoVehiculo();
                        break;
                    case 2:
                        agregarCostoMantenimiento();
                        break;
                    case 3:
                        listarFlotaCompleta();
                        break;
                    case 4:
                        consultarVehiculoPorPlaca();
                        break;
                    case 5:
                        mostrarReporteFinanciero();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("ERROR: Entrada inválida. Por favor, ingrese un número para la opción.");
                scanner.nextLine(); // Limpiar el buffer para evitar bucle infinito
                opcion = -1;
            } catch (Exception e) {
                System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
    }

    private void mostrarBienvenida() {
        System.out.println("==================================================");
        System.out.println("   SISTEMA DE GESTIÓN DE FLOTA DE VEHÍCULOS V1.0  ");
        System.out.println("==================================================");
    }

    private void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Registrar nuevo vehículo");
        System.out.println("2. Agregar costo de mantenimiento a vehículo");
        System.out.println("3. Listar flota completa");
        System.out.println("4. Consultar vehículo por placa (Detalle de costos)");
        System.out.println("5. Mostrar reporte financiero de la flota");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void registrarNuevoVehiculo() {
        System.out.println("\n--- REGISTRO DE NUEVO VEHÍCULO ---");
        System.out.print("Ingrese Placa (ej: ABC-123): ");
        String placa = scanner.nextLine().trim().toUpperCase();

        if (gestor.findVehicleByPlate(placa).isPresent()) {
            System.err.println("ERROR: Ya existe un vehículo con la placa " + placa);
            return;
        }

        System.out.print("Ingrese Modelo (ej: Toyota Hilux 2020): ");
        String modelo = scanner.nextLine();

        int kilometraje = -1;
        while (kilometraje < 0) {
            System.out.print("Ingrese Kilometraje actual: ");
            try {
                kilometraje = scanner.nextInt();
                if (kilometraje < 0) {
                    System.err.println("ERROR: El kilometraje debe ser un valor positivo.");
                }
            } catch (InputMismatchException e) {
                System.err.println(
                        "ERROR: Entrada inválida. Por favor, ingrese solo números enteros para el kilometraje.");
            } finally {
                scanner.nextLine(); // Consumir nueva línea
            }
        }

        Vehicle nuevoVehiculo = new Vehicle(placa, modelo, kilometraje);
        gestor.addVehicle(nuevoVehiculo);
        System.out.println("\n¡Vehículo " + placa + " registrado con éxito!");
    }

    private void agregarCostoMantenimiento() {
        System.out.println("\n--- AGREGAR COSTO DE MANTENIMIENTO ---");
        System.out.print("Ingrese Placa del vehículo: ");
        String placa = scanner.nextLine().trim().toUpperCase();

        Optional<Vehicle> vehiculoOpt = gestor.findVehicleByPlate(placa);

        if (vehiculoOpt.isPresent()) {
            Vehicle vehiculo = vehiculoOpt.get();
            double costo = -1.0;

            while (costo < 0) {
                System.out.print("Ingrese el monto del costo (ej: 1200.50): ");
                try {
                    costo = scanner.nextDouble();
                    if (costo < 0) {
                        System.err.println("ERROR: El costo debe ser un valor monetario positivo.");
                    }
                } catch (InputMismatchException e) {
                    System.err.println(
                            "ERROR: Entrada inválida. Por favor, ingrese un número decimal o entero para el costo.");
                } finally {
                    scanner.nextLine(); // Consumir nueva línea
                }
            }

            vehiculo.addCost(costo);
            System.out.println("\nCosto de $" + String.format(FORMATO_MONEDA, costo) +
                    " agregado con éxito al vehículo " + vehiculo.getModel() + " (" + placa + ").");
        } else {
            System.err.println("ERROR: Vehículo con placa " + placa + " no encontrado.");
        }
    }

    private void listarFlotaCompleta() {
        List<Vehicle> flota = gestor.getFleet();

        System.out.println("\n--- LISTADO COMPLETO DE LA FLOTA (" + flota.size() + " Unidades) ---");
        // Formato Profesional (Requisito 4.4: Alineación con System.out.printf)
        System.out.printf("| %-10s | %-25s | %-12s | %-15s |\n", "PLACA", "MODELO", "KM ACTUAL", "COSTO TOTAL");
        System.out.println("|------------|---------------------------|--------------|-----------------|");

        if (flota.isEmpty()) {
            System.out.println("  No hay vehículos registrados en la flota.");
            System.out.println("|------------|---------------------------|--------------|-----------------|");
            return;
        }

        for (Vehicle v : flota) {
            System.out.printf("| %-10s | %-25s | %-12d | $ %13s |\n",
                    v.getPlaque(),
                    v.getModel(),
                    v.getMileage(),
                    String.format(FORMATO_MONEDA, v.calculateCostTotal()));
        }
        System.out.println("|------------|---------------------------|--------------|-----------------|");
    }

    private void consultarVehiculoPorPlaca() {
        System.out.println("\n--- CONSULTA DE VEHÍCULO POR PLACA ---");
        System.out.print("Ingrese Placa del vehículo a consultar: ");
        String placa = scanner.nextLine().trim().toUpperCase();

        Optional<Vehicle> vehiculoOpt = gestor.findVehicleByPlate(placa);

        if (vehiculoOpt.isPresent()) {
            Vehicle v = vehiculoOpt.get();
            System.out.println("\n[ VEHÍCULO ENCONTRADO ]");
            System.out.println("Placa: " + v.getPlaque());
            System.out.println("Modelo: " + v.getModel());
            System.out.println("Kilometraje: " + v.getMileage() + " km");

            List<Double> costos = v.getCostsMaintenance();
            System.out.println("\nHistorial de Costos (" + costos.size() + " Registros):");

            if (costos.isEmpty()) {
                System.out.println("  No hay costos de mantenimiento registrados para esta unidad.");
            } else {
                for (int i = 0; i < costos.size(); i++) {
                    System.out.printf("  - Costo %d: $ %s\n", (i + 1), String.format(FORMATO_MONEDA, costos.get(i)));
                }
            }

            System.out.printf("\nCOSTO TOTAL ACUMULADO: $ %s\n", String.format(FORMATO_MONEDA, v.calculateCostTotal()));
        } else {
            System.err.println("ERROR: Vehículo con placa " + placa + " no encontrado.");
        }
    }

    private void mostrarReporteFinanciero() {
        System.out.println("\n--- REPORTE FINANCIERO DE LA FLOTA ---");

        double costoTotal = gestor.calculateTotalFleetMaintenanceCost();
        double costoPromedio = gestor.calculateAverageCostPerVehicle();
        int totalVehiculos = gestor.getFleet().size();

        System.out.printf("Vehículos en la Flota: %d unidades\n", totalVehiculos);
        System.out.printf("Costo Total de Mantenimiento Acumulado: $ %s\n", String.format(FORMATO_MONEDA, costoTotal));
        System.out.printf("Costo Promedio por Vehículo: $ %s\n", String.format(FORMATO_MONEDA, costoPromedio));

        if (totalVehiculos > 0) {
            // Se calcula el vehículo con mayor gasto para el reporte financiero.
            Optional<Vehicle> masCostoso = gestor.getFleet().stream()
                    .max((v1, v2) -> Double.compare(v1.calculateCostTotal(), v2.calculateCostTotal()));

            if (masCostoso.isPresent()) {
                Vehicle v = masCostoso.get();
                System.out.printf("\nVehículo con Mayor Gasto:\n  -> %s (%s) con un total de $ %s\n",
                        v.getModel(), v.getPlaque(), String.format(FORMATO_MONEDA, v.calculateCostTotal()));
            }
        }
        System.out.println("---------------------------------------------");
    }
}