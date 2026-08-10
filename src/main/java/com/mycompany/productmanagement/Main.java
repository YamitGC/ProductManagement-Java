package com.mycompany.productmanagement;

import javax.swing.SwingUtilities;
import com.mycompany.productmanagement.repository.ProductoRepository;
import com.mycompany.productmanagement.service.ProductoService;
import com.mycompany.productmanagement.controller.ProductoController;
import com.mycompany.productmanagement.model.ProductoFisico;
import com.mycompany.productmanagement.model.ProductoDigital;
import com.mycompany.productmanagement.view.VentanaPrincipal;


public class Main {

    public static void main(String[] args) {
        ProductoRepository repositorio = new ProductoRepository();
        ProductoService service = new ProductoService(repositorio);
        ProductoController controller = new ProductoController(service);

        registrarDatosIniciales(controller);

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(controller);
            ventana.setVisible(true);
        });
    }

    private static void registrarDatosIniciales(ProductoController controller) {
        controller.registrarProducto(new ProductoFisico(
                "F001", "Computador portátil", 3500000, 4, true, 2.5, 35000
        ));
        controller.registrarProducto(new ProductoFisico(
                "F002", "Escritorio", 800000, 3, true, 25, 90000
        ));
        controller.registrarProducto(new ProductoDigital(
                "D001", "Curso de Java", 120000, 50, true, 3.5, "MP4"
        ));
        controller.registrarProducto(new ProductoDigital(
                "D002", "Licencia de software", 450000, 15, true, 7, "ZIP"
        ));
    }
}