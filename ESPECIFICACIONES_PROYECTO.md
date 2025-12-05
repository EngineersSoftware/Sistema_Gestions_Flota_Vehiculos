# Sistema de Gestión de Flota de Vehículos

## 1. Contexto y Justificación del Problema

Una pequeña empresa de logística que opera en un mercado competitivo requiere optimizar la gestión de sus activos rodantes para mantener la rentabilidad. Actualmente, monitorear y controlar los costos operativos de su flota de vehículos es un proceso manual y disperso. Esto genera ineficiencias, retrasos en la identificación de vehículos con alto consumo de recursos y dificulta la planificación presupuestaria para futuros mantenimientos.

Es crucial para la toma de decisiones financieras poder registrar cada vehículo, asociarle un historial detallado de costos de mantenimiento (reparaciones, servicios, etc.), y calcular métricas financieras clave. La capacidad de identificar el vehículo con el costo de mantenimiento más alto o el costo promedio por unidad es vital para la programación de bajas o reemplazos en la flota.

El desarrollo de esta aplicación de consola busca centralizar esta información, proporcionando una base de datos estructurada y herramientas de cálculo inmediatas para mejorar la eficiencia operativa y el control presupuestario.

---

## 2. Objetivo General y Funciones Específicas del Programa

### Objetivo General
Desarrollar una aplicación de consola en Java que demuestre el dominio de la Programación Orientada a Objetos (POO) y el manejo de colecciones dinámicas mediante un `ArrayList`. La aplicación debe ser robusta y eficiente.

### Funciones Clave
La herramienta debe permitir al administrador ejecutar las siguientes funciones esenciales:

1. **Ingreso y Listado de Vehículos**:  
   Registrar nuevos vehículos con sus datos base y presentar de forma tabulada y ordenada un listado completo de la flota.

2. **Cálculo General (Métrica Financiera)**:  
   - Calcular el **Costo Total Acumulado** de mantenimiento de toda la flota.  
   - Calcular el **costo promedio de mantenimiento por vehículo**, proporcionando una métrica de eficiencia unitaria.

3. **Consulta por Registro**:  
   Implementar un mecanismo de búsqueda eficiente basado en la **Placa** del vehículo. Al encontrar el registro, debe mostrar información detallada del vehículo, incluyendo el listado completo de todos los costos de mantenimiento asociados a esa unidad.

---

## 3. Descripción Detallada de los Datos a Gestionar y el Modelo POO

El concepto principal a modelar es el **Vehículo (Vehiculo)**. La estructura de la clase y sus atributos se fundamentan en la necesidad de asociar una entidad única con una colección dinámica de gastos.

### Atributos de la Clase Vehiculo

| **Atributo**          | **Tipo de Dato**       | **Descripción**                                                                 | **Relevancia en el Modelo**                                      |
|------------------------|------------------------|---------------------------------------------------------------------------------|------------------------------------------------------------------|
| `placa`               | `String`              | Identificador único del vehículo (criterio de búsqueda principal).              | Clave primaria lógica del objeto.                               |
| `modelo`              | `String`              | Marca, modelo y año del vehículo (ej: "Toyota Hilux 2020").                     | Detalle descriptivo para reportes.                              |
| `kilometraje`         | `int`                 | Kilometraje actual del vehículo al momento del registro.                        | Necesario para futuros cálculos de costo por kilómetro.         |
| `costosMantenimiento` | `ArrayList<Double>`   | Arreglo dinámico para almacenar todos los montos monetarios incurridos.         | Agregación esencial. Permite historial de gastos variables.     |

### Métodos de la Clase Vehiculo
La clase **Vehiculo** debe implementar:
- **Métodos de acceso** (`getters` y `setters`).
- Un método de cálculo interno, como `calcularCostoTotal()`, que itere sobre el `ArrayList<Double>` para obtener la suma de los gastos de la unidad.

---

## 4. Requisitos Técnicos y Conclusiones de Aprendizaje Profundizadas

### 4.1. Modelado POO y Uso del Arreglo
- **Modelado y POO**:  
  Se implementa el principio de **Agregación**, donde la clase `Vehiculo` contiene internamente un `ArrayList<Double>`.  
  Esta estructura simula la relación uno-a-muchos (Un Vehículo tiene Múltiples Costos), demostrando una comprensión avanzada del manejo de colecciones dinámicas para datos homogéneos.  
  Este diseño aísla la lógica de cálculo dentro del objeto `Vehiculo`, siguiendo el principio de encapsulamiento.

### 4.2. Modularidad y Responsabilidad Única
- **Modularidad (Separación de Preocupaciones)**:  
  La solución está dividida en tres módulos claros, facilitando el mantenimiento y la escalabilidad:
  1. **Vehiculo (Entidad)**: Responsable de la estructura de datos y los cálculos inherentes a un solo vehículo (ej., `calcularCostoTotal`).
  2. **GestorFlota (Lógica de Negocio)**: Responsable de manejar la colección (`ArrayList<Vehiculo>`), la persistencia simulada y las operaciones a nivel de flota (ej., `calcularCostoTotalFlota`, `buscarVehiculo`).
  3. **SistemaFlota (Interfaz y Main)**: Responsable de la interacción con el usuario, la presentación del menú y la orquestación del flujo del programa.

### 4.3. Robustez y Manejo de Errores
- **Robustez y Validaciones**:  
  Se requiere el uso intensivo de bloques `try-catch` para asegurar la solidez del programa.  
  Las validaciones obligatorias incluyen:
  - Manejo de la `InputMismatchException` al ingresar opciones del menú y datos numéricos (como Kilometraje o Costos).
  - Validación de la conversión de texto a número, previniendo fallos críticos.
  - Asegurar que los datos numéricos ingresados (ej., costos) sean positivos y coherentes, solicitando la reintroducción de datos si son incorrectos.

### 4.4. Formato de Salida Profesional
- **Formato de Salida**:  
  Para asegurar la profesionalidad de los reportes, se exige la aplicación de `System.out.printf()`:
  - **Alineación**: Las columnas del reporte (Placa, Modelo, Kilometraje, Costo Total) deben estar perfectamente alineadas usando especificadores de ancho (`%s`, `%d`).
  - **Máscaras Numéricas**: Uso obligatorio de la máscara `%,.2f` para todos los valores monetarios, garantizando dos decimales y el separador de miles (crucial para cifras de costos) y mejorando la legibilidad de los reportes financieros.
