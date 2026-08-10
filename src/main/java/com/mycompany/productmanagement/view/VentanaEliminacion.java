package com.mycompany.productmanagement.view;

import java.awt.FlowLayout;
import javax.swing.*;
import com.mycompany.productmanagement.controller.ProductoController;

/**
 * Ventana para eliminar un producto por código, con confirmación previa.
 */
public class VentanaEliminacion extends JFrame {
    private ProductoController controller;
    private JTextField txtCodigo;

    public VentanaEliminacion(ProductoController controller) {
        this.controller = controller;
        configurarVentana();
        construirComponentes();
    }

    private void configurarVentana() {
        setTitle("Eliminar producto");
        setSize(380, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }

    private void construirComponentes() {
        JPanel panel = new JPanel(new FlowLayout());
        txtCodigo = new JTextField(15);
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRegresar = new JButton("Regresar");

        panel.add(new JLabel("Código del producto:"));
        panel.add(txtCodigo);
        panel.add(btnEliminar);
        panel.add(btnRegresar);

        btnEliminar.addActionListener(e -> eliminarProducto());
        btnRegresar.addActionListener(e -> dispose());

        add(panel);
    }

    private void eliminarProducto() {
        String codigo = txtCodigo.getText();

        if (codigo == null || codigo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un código.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar el producto?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return; // el usuario canceló, no se elimina nada
        }

        try {
            controller.eliminarProducto(codigo);
            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
            txtCodigo.setText("");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
