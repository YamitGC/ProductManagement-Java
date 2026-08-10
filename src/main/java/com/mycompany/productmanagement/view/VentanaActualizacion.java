package com.mycompany.productmanagement.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;
import com.mycompany.productmanagement.controller.ProductoController;
import com.mycompany.productmanagement.model.Producto;
import com.mycompany.productmanagement.model.ProductoFisico;
import com.mycompany.productmanagement.model.ProductoDigital;

/**
 * Ventana para actualizar los datos de un producto existente.
 * El código del producto no se puede modificar.
 */
public class VentanaActualizacion extends JFrame {
    private ProductoController controller;

    private JTextField txtCodigo;
    private JButton btnCargar;

    private JTextField txtNombre;
    private JTextField txtPrecioBase;
    private JTextField txtCantidad;
    private JCheckBox chkActivo;
    private JTextField txtPeso;
    private JTextField txtCostoEnvio;
    private JTextField txtTamanio;
    private JTextField txtFormato;
    private JButton btnActualizar;
    private JButton btnRegresar;

    private Producto productoCargado;

    public VentanaActualizacion(ProductoController controller) {
        this.controller = controller;
        configurarVentana();
        construirComponentes();
        habilitarCamposDeEdicion(false);
    }

    private void configurarVentana() {
        setTitle("Actualizar producto");
        setSize(420, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }

    private void construirComponentes() {
        JPanel panelBusqueda = new JPanel(new FlowLayout());
        txtCodigo = new JTextField(12);
        btnCargar = new JButton("Cargar datos");
        panelBusqueda.add(new JLabel("Código:"));
        panelBusqueda.add(txtCodigo);
        panelBusqueda.add(btnCargar);

        JPanel panelDatos = new JPanel(new GridLayout(9, 2, 5, 5));
        panelDatos.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        txtNombre = new JTextField();
        txtPrecioBase = new JTextField();
        txtCantidad = new JTextField();
        chkActivo = new JCheckBox("Activo");
        txtPeso = new JTextField();
        txtCostoEnvio = new JTextField();
        txtTamanio = new JTextField();
        txtFormato = new JTextField();

        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(txtNombre);
        panelDatos.add(new JLabel("Precio base:"));
        panelDatos.add(txtPrecioBase);
        panelDatos.add(new JLabel("Cantidad disponible:"));
        panelDatos.add(txtCantidad);
        panelDatos.add(new JLabel("Estado:"));
        panelDatos.add(chkActivo);
        panelDatos.add(new JLabel("Peso (kg):"));
        panelDatos.add(txtPeso);
        panelDatos.add(new JLabel("Costo de envío:"));
        panelDatos.add(txtCostoEnvio);
        panelDatos.add(new JLabel("Tamaño del archivo (GB):"));
        panelDatos.add(txtTamanio);
        panelDatos.add(new JLabel("Formato:"));
        panelDatos.add(txtFormato);

        btnActualizar = new JButton("Actualizar");
        btnRegresar = new JButton("Regresar");
        JPanel panelInferior = new JPanel();
        panelInferior.add(btnActualizar);
        panelInferior.add(btnRegresar);

        btnCargar.addActionListener(e -> cargarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnRegresar.addActionListener(e -> dispose());

        add(panelBusqueda, BorderLayout.NORTH);
        add(panelDatos, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargarProducto() {
        String codigo = txtCodigo.getText();
        try {
            productoCargado = controller.buscarProducto(codigo);

            txtNombre.setText(productoCargado.getNombre());
            txtPrecioBase.setText(String.valueOf(productoCargado.getPrecioBase()));
            txtCantidad.setText(String.valueOf(productoCargado.getCantidadDisponible()));
            chkActivo.setSelected(productoCargado.isActivo());

            if (productoCargado instanceof ProductoFisico) {
                ProductoFisico fisico = (ProductoFisico) productoCargado;
                txtPeso.setText(String.valueOf(fisico.getPeso()));
                txtCostoEnvio.setText(String.valueOf(fisico.getCostoEnvio()));
                txtTamanio.setText("");
                txtFormato.setText("");
                txtPeso.setEnabled(true);
                txtCostoEnvio.setEnabled(true);
                txtTamanio.setEnabled(false);
                txtFormato.setEnabled(false);
            } else if (productoCargado instanceof ProductoDigital) {
                ProductoDigital digital = (ProductoDigital) productoCargado;
                txtTamanio.setText(String.valueOf(digital.getTamanioArchivo()));
                txtFormato.setText(digital.getFormato());
                txtPeso.setText("");
                txtCostoEnvio.setText("");
                txtPeso.setEnabled(false);
                txtCostoEnvio.setEnabled(false);
                txtTamanio.setEnabled(true);
                txtFormato.setEnabled(true);
            }

            habilitarCamposDeEdicion(true);
            txtCodigo.setEnabled(false); // el código no se puede modificar

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            productoCargado = null;
            habilitarCamposDeEdicion(false);
        }
    }

    private void actualizarProducto() {
        if (productoCargado == null) {
            JOptionPane.showMessageDialog(this, "Primero debe cargar un producto válido.");
            return;
        }

        try {
            String codigo = productoCargado.getCodigo(); // no se modifica
            String nombre = txtNombre.getText();
            double precioBase = Double.parseDouble(txtPrecioBase.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());
            boolean activo = chkActivo.isSelected();

            Producto productoActualizado;

            if (productoCargado instanceof ProductoFisico) {
                double peso = Double.parseDouble(txtPeso.getText());
                double costoEnvio = Double.parseDouble(txtCostoEnvio.getText());
                productoActualizado = new ProductoFisico(codigo, nombre, precioBase, cantidad, activo, peso, costoEnvio);
            } else {
                double tamanio = Double.parseDouble(txtTamanio.getText());
                String formato = txtFormato.getText();
                productoActualizado = new ProductoDigital(codigo, nombre, precioBase, cantidad, activo, tamanio, formato);
            }

            controller.actualizarProducto(productoActualizado);
            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Los campos numéricos (precio, cantidad, peso, costo de envío o tamaño) deben ser valores numéricos válidos.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void habilitarCamposDeEdicion(boolean habilitar) {
        txtNombre.setEnabled(habilitar);
        txtPrecioBase.setEnabled(habilitar);
        txtCantidad.setEnabled(habilitar);
        chkActivo.setEnabled(habilitar);
        txtPeso.setEnabled(habilitar);
        txtCostoEnvio.setEnabled(habilitar);
        txtTamanio.setEnabled(habilitar);
        txtFormato.setEnabled(habilitar);
        btnActualizar.setEnabled(habilitar);
    }
}
