package com.mycompany.productmanagement.view;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.mycompany.productmanagement.controller.ProductoController;
import com.mycompany.productmanagement.model.Producto;
import com.mycompany.productmanagement.model.ProductoFisico;

/**
 * Ventana que muestra el listado completo de productos en una tabla.
 */
public class VentanaListado extends JFrame {
    private ProductoController controller;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private static final String[] COLUMNAS = {
        "Código", "Nombre", "Tipo", "Precio base", "Precio final", "Cantidad", "Activo"
    };

    public VentanaListado(ProductoController controller) {
        this.controller = controller;
        configurarVentana();
        construirComponentes();
        cargarDatos();
    }

    private void configurarVentana() {
        setTitle("Listado de productos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }

    private void construirComponentes() {
        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla de solo lectura
            }
        };
        tabla = new JTable(modeloTabla);

        JButton btnActualizarTabla = new JButton("Actualizar listado");
        btnActualizarTabla.addActionListener(e -> cargarDatos());

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> dispose());

        JPanel panelInferior = new JPanel();
        panelInferior.add(btnActualizarTabla);
        panelInferior.add(btnRegresar);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargarDatos() {
        modeloTabla.setRowCount(0); // limpia la tabla antes de recargar
        ArrayList<Producto> productos = controller.consultarProductos();

        for (Producto producto : productos) {
            String tipo = (producto instanceof ProductoFisico) ? "Físico" : "Digital";
            Object[] fila = {
                producto.getCodigo(),
                producto.getNombre(),
                tipo,
                producto.getPrecioBase(),
                producto.calcularPrecioFinal(),
                producto.getCantidadDisponible(),
                producto.isActivo() ? "Sí" : "No"
            };
            modeloTabla.addRow(fila);
        }
    }
}
