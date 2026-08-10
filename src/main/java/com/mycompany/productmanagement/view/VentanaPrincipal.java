package com.mycompany.productmanagement.view;

import java.awt.GridLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import com.mycompany.productmanagement.controller.ProductoController;

/**
 * Ventana principal de la aplicación. Desde aquí se accede al resto
 * de las ventanas del sistema.
 */
public class VentanaPrincipal extends JFrame {
    private ProductoController controller;

    public VentanaPrincipal(ProductoController controller) {
        this.controller = controller;
        configurarVentana();
        construirComponentes();
    }

    private void configurarVentana() {
        setTitle("Gestión de Productos - Menú principal");
        setSize(420, 420);
        setLocationRelativeTo(null); // centra la ventana en la pantalla
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        setResizable(false);
    }

    private void construirComponentes() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton btnRegistrar = new JButton("Registrar producto");
        JButton btnListar = new JButton("Listar productos");
        JButton btnBuscar = new JButton("Buscar producto");
        JButton btnActualizar = new JButton("Actualizar producto");
        JButton btnEliminar = new JButton("Eliminar producto");
        JButton btnSalir = new JButton("Salir");

        Font fuente = new Font("Arial", Font.PLAIN, 13);
        for (JButton boton : new JButton[]{btnRegistrar, btnListar, btnBuscar,
                btnActualizar, btnEliminar, btnSalir}) {
            boton.setFont(fuente);
        }

        btnRegistrar.addActionListener(e -> new VentanaRegistro(controller).setVisible(true));
        btnListar.addActionListener(e -> new VentanaListado(controller).setVisible(true));
        btnBuscar.addActionListener(e -> new VentanaBusqueda(controller).setVisible(true));
        btnActualizar.addActionListener(e -> new VentanaActualizacion(controller).setVisible(true));
        btnEliminar.addActionListener(e -> new VentanaEliminacion(controller).setVisible(true));
        btnSalir.addActionListener(e -> confirmarSalida());

        panel.add(btnRegistrar);
        panel.add(btnListar);
        panel.add(btnBuscar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnSalir);

        add(panel);

        // Cierre controlado también desde el botón "X" de la ventana
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                confirmarSalida();
            }
        });
    }

    private void confirmarSalida() {
        int respuesta = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea salir?",
                "Confirmar salida",
                javax.swing.JOptionPane.YES_NO_OPTION
        );
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
