package com.mycompany.productmanagement.controller;

import java.util.ArrayList;
import com.mycompany.productmanagement.model.Producto;
import com.mycompany.productmanagement.service.ProductoService;

/**
 * Capa controller: recibe las acciones ejecutadas desde las ventanas (JFrame)
 * y las delega a la capa service. No contiene lógica de negocio ni accede
 * directamente al repositorio.
 *
 * Flujo: JFrame -> Controller -> Service -> Repository -> ArrayList
 */
public class ProductoController {
    private ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    public void registrarProducto(Producto producto) {
        service.registrarProducto(producto);
    }

    public ArrayList<Producto> consultarProductos() {
        return service.listarProductos();
    }

    public Producto buscarProducto(String codigo) {
        return service.buscarProducto(codigo);
    }

    public void actualizarProducto(Producto producto) {
        service.actualizarProducto(producto);
    }

    public void eliminarProducto(String codigo) {
        service.eliminarProducto(codigo);
    }

    public double calcularValorTotalInventario() {
        return service.calcularValorTotalInventario();
    }
}
