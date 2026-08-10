package com.mycompany.productmanagement.view;

import java.awt.GridLayout;
import javax.swing.*;
import com.mycompany.productmanagement.controller.ProductoController;
import com.mycompany.productmanagement.model.Producto;
import com.mycompany.productmanagement.model.ProductoFisico;
import com.mycompany.productmanagement.model.ProductoDigital;

/**
 * Ventana para registrar un nuevo producto (físico o digital).
 */
public class VentanaRegistro extends JFrame {
    private ProductoController controller;

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtPrecioBase;
    private JTextField txtCantidad;
    private JComboBox<String> comboTipo;
    private JTextField txtPeso;
    private JTextField txtCostoEnvio;
    private JTextField txtTamanio;
    private JTextField txtFormato;
    private JCheckBox chkActivo;

    private JButton btnRegistrar;
    private JButton btnLimpiar;
    private JButton btnRegresar;

    public VentanaRegistro(ProductoController controller) {
        this.controller = controller;
        configurarVentana();
        construirComponentes();
        actualizarCamposSegunTipo();
    }

    private void configurarVentana() {
        setTitle("Registrar producto");
        setSize(420, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    private void construirComponentes() {
        JPanel panel = new JPanel(new GridLayout(13, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtPrecioBase = new JTextField();
        txtCantidad = new JTextField();
        comboTipo = new JComboBox<>(new String[]{"Producto físico", "Producto digital"});
        txtPeso = new JTextField();
        txtCostoEnvio = new JTextField();
        txtTamanio = new JTextField();
        txtFormato = new JTextField();
        chkActivo = new JCheckBox("Activo", true);

        panel.add(new JLabel("Código:"));
        panel.add(txtCodigo);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Precio base:"));
        panel.add(txtPrecioBase);
        panel.add(new JLabel("Cantidad disponible:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Tipo de producto:"));
        panel.add(comboTipo);
        panel.add(new JLabel("Peso (kg):"));
        panel.add(txtPeso);
        panel.add(new JLabel("Costo de envío:"));
        panel.add(txtCostoEnvio);
        panel.add(new JLabel("Tamaño del archivo (GB):"));
        panel.add(txtTamanio);
        panel.add(new JLabel("Formato:"));
        panel.add(txtFormato);
        panel.add(new JLabel("Estado:"));
        panel.add(chkActivo);

        btnRegistrar = new JButton("Registrar");
        btnLimpiar = new JButton("Limpiar");
        btnRegresar = new JButton("Regresar");

        panel.add(btnRegistrar);
        panel.add(btnLimpiar);
        panel.add(btnRegresar);

        comboTipo.addActionListener(e -> actualizarCamposSegunTipo());
        btnRegistrar.addActionListener(e -> registrarProducto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnRegresar.addActionListener(e -> dispose());

        add(panel);
    }

    private void actualizarCamposSegunTipo() {
        boolean esFisico = comboTipo.getSelectedItem().equals("Producto físico");
        txtPeso.setEnabled(esFisico);
        txtCostoEnvio.setEnabled(esFisico);
        txtTamanio.setEnabled(!esFisico);
        txtFormato.setEnabled(!esFisico);
    }

    private void registrarProducto() {
        try {
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            double precioBase = Double.parseDouble(txtPrecioBase.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());
            boolean activo = chkActivo.isSelected();

            Producto producto;

            if (comboTipo.getSelectedItem().equals("Producto físico")) {
                double peso = Double.parseDouble(txtPeso.getText());
                double costoEnvio = Double.parseDouble(txtCostoEnvio.getText());
                producto = new ProductoFisico(codigo, nombre, precioBase, cantidad, activo, peso, costoEnvio);
            } else {
                double tamanio = Double.parseDouble(txtTamanio.getText());
                String formato = txtFormato.getText();
                producto = new ProductoDigital(codigo, nombre, precioBase, cantidad, activo, tamanio, formato);
            }

            controller.registrarProducto(producto);
            JOptionPane.showMessageDialog(this, "Producto registrado correctamente.");
            limpiarCampos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Los campos numéricos (precio, cantidad, peso, costo de envío o tamaño) deben ser valores numéricos válidos.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecioBase.setText("");
        txtCantidad.setText("");
        txtPeso.setText("");
        txtCostoEnvio.setText("");
        txtTamanio.setText("");
        txtFormato.setText("");
        chkActivo.setSelected(true);
        comboTipo.setSelectedIndex(0);
    }
}
