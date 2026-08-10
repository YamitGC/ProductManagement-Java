package com.mycompany.productmanagement.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import com.mycompany.productmanagement.controller.ProductoController;
import com.mycompany.productmanagement.model.Producto;
import com.mycompany.productmanagement.model.ProductoFisico;

/**
 * Ventana para buscar un producto por su código.
 */
public class VentanaBusqueda extends JFrame {
    private ProductoController controller;
    private JTextField txtCodigo;
    private JTextArea areaResultado;

    public VentanaBusqueda(ProductoController controller) {
        this.controller = controller;
        configurarVentana();
        construirComponentes();
    }

    private void configurarVentana() {
        setTitle("Buscar producto");
        setSize(420, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }

    private void construirComponentes() {
        JPanel panelSuperior = new JPanel(new FlowLayout());
        txtCodigo = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");
        panelSuperior.add(new JLabel("Código:"));
        panelSuperior.add(txtCodigo);
        panelSuperior.add(btnBuscar);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);

        JButton btnRegresar = new JButton("Regresar");
        JPanel panelInferior = new JPanel();
        panelInferior.add(btnRegresar);

        btnBuscar.addActionListener(e -> buscarProducto());
        btnRegresar.addActionListener(e -> dispose());

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void buscarProducto() {
        String codigo = txtCodigo.getText();
        try {
            Producto producto = controller.buscarProducto(codigo);
            String tipo = (producto instanceof ProductoFisico) ? "Producto físico" : "Producto digital";

            StringBuilder texto = new StringBuilder();
            texto.append("Código: ").append(producto.getCodigo()).append("\n");
            texto.append("Nombre: ").append(producto.getNombre()).append("\n");
            texto.append("Tipo: ").append(tipo).append("\n");
            texto.append("Precio base: ").append(producto.getPrecioBase()).append("\n");
            texto.append("Precio final: ").append(producto.calcularPrecioFinal()).append("\n");
            texto.append("Cantidad disponible: ").append(producto.getCantidadDisponible()).append("\n");
            texto.append("Estado: ").append(producto.isActivo() ? "Activo" : "Inactivo").append("\n");
            texto.append("--- Información específica ---\n");
            texto.append(producto.mostrarInformacion());

            areaResultado.setText(texto.toString());

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            areaResultado.setText("");
        }
    }
}
