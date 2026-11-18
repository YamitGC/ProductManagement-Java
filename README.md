# ProductManagement-Java

Aplicación de escritorio desarrollada en **Java 21** con **Swing** para la gestión de inventario de productos físicos y digitales. El proyecto implementa una **arquitectura por capas** y principios de Programación Orientada a Objetos (abstracción, herencia, polimorfismo y encapsulamiento) con validaciones centralizadas de negocio.

---

## Funcionalidades principales

- **Registro de productos:** Alta de productos físicos (`ProductoFisico`) y digitales (`ProductoDigital`) con código único.
- **Listado de inventario:** Visualización general de todos los productos registrados.
- **Búsqueda por código:** Consulta rápida de la información detallada de un producto específico.
- **Actualización de productos:** Modificación de atributos existentes manteniendo las validaciones de dominio.
- **Eliminación de productos:** Baja de productos por código.
- **Cálculo del valor total del inventario:** Cálculo polimórfico del precio final y valor acumulado según el tipo de producto.
- **Datos precargados:** Al iniciar la aplicación se cargan 4 productos de ejemplo (`F001`, `F002`, `D001`, `D002`) para probar los flujos inmediatamente.

---

## Modelo de dominio y reglas de negocio

La jerarquía parte de la clase abstracta `Producto` con validaciones en sus *setters* y en `ProductoService`:

- **Reglas generales (`Producto` / `ProductoService`):**
  - El código y el nombre no pueden estar vacíos.
  - No se permiten códigos duplicados al registrar.
  - El `precioBase` debe ser mayor que `0`.
  - La `cantidadDisponible` no puede ser negativa.
- **Producto físico (`ProductoFisico`):**
  - Atributos adicionales: `peso` (> 0) y `costoEnvio` (>= 0).
  - **Precio final:** `precioBase + costoEnvio`, con un recargo adicional del **8% sobre el precio base** si `peso > 10`.
- **Producto digital (`ProductoDigital`):**
  - Atributos adicionales: `tamanioArchivo` (> 0) y `formato` (no vacío).
  - **Precio final:** Descuento del **5%** si `tamanioArchivo > 5`, o del **10%** en caso contrario.

---

## Arquitectura del proyecto

Flujo de responsabilidades: `View (Swing) -> Controller -> Service -> Repository (en memoria)`

```text
src/main/java/com/mycompany/productmanagement/
├── Main.java                       # Punto de entrada, wiring de capas y datos iniciales
├── model/
│   ├── Producto.java               # Clase abstracta base del dominio
│   ├── ProductoFisico.java         # Subclase con peso y costo de envío
│   └── ProductoDigital.java        # Subclase con tamaño de archivo y formato
├── repository/
│   └── ProductoRepository.java     # Persistencia en memoria (ArrayList)
├── service/
│   └── ProductoService.java        # Reglas de negocio, validaciones y cálculo de inventario
├── controller/
│   └── ProductoController.java     # Mediador entre la interfaz Swing y la capa de servicio
└── view/
    ├── VentanaPrincipal.java       # Menú principal de navegación
    ├── VentanaRegistro.java        # Formulario de creación de productos
    ├── VentanaListado.java         # Vista tabular de productos
    ├── VentanaBusqueda.java        # Consulta por código
    ├── VentanaActualizacion.java   # Edición de productos existentes
    └── VentanaEliminacion.java     # Eliminación por código
```

---

## Stack tecnológico

- **Lenguaje:** Java 21
- **Interfaz gráfica:** Java Swing (`javax.swing`)
- **Gestión de proyecto / build:** Apache Maven
- **Almacenamiento:** En memoria (`ArrayList`)

---

## Requisitos y ejecución

### Prerrequisitos
- JDK 21 o superior
- Apache Maven 3.8+

### Clonar y ejecutar

```bash
git clone https://github.com/YamitGC/ProductManagement-Java.git
cd ProductManagement-Java
mvn compile
mvn exec:java -Dexec.mainClass="com.mycompany.productmanagement.Main"
```

También puedes abrir el proyecto directamente en IntelliJ IDEA, NetBeans o VS Code y ejecutar la clase `com.mycompany.productmanagement.Main`.

---

## Autor

**Yamit Garcia** — [@YamitGC](https://github.com/YamitGC)
