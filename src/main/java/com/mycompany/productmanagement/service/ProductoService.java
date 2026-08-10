/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productmanagement.service;

import java.util.ArrayList;
import com.mycompany.productmanagement.repository.ProductoRepository;
import com.mycompany.productmanagement.model.Producto;
/**
 *
 * @author Coder
 */
public class ProductoService {
    private ProductoRepository repositorio;

    public ProductoService(ProductoRepository repositorio){
        this.repositorio = repositorio;
    }
    
    public void registrarProducto(Producto producto){
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del producto no puede ir vacío.");
        }
        
        if (producto.getCodigo() == null || producto.getCodigo().trim().isEmpty()){
            throw new IllegalArgumentException("El codigo del producto no puede estar vacío.");
        }
        
        if (producto.getPrecioBase() <= 0){
            throw new IllegalArgumentException("El precio base debe ser mayor a cero.");
        }
        
        if (producto.getCantidadDisponible() < 0){
            throw new IllegalArgumentException("La cantidad disponible no puede ser negativa");
        }
        
        if (repositorio.existeCodigo(producto.getCodigo())){
            throw new IllegalArgumentException("Error. Un producto ya tiene ese codigo asignado.");
        }
        
        repositorio.guardar(producto);
    }
    
    public ArrayList<Producto> listarProductos(){
        return repositorio.listarTodos();
    }
    
    public Producto buscarProducto(String codigo){
        Producto resultado = repositorio.buscarPorCodigo(codigo);
        if (resultado == null){
            throw new IllegalArgumentException("Error. codigo inexistente o verifica si lo colocaste bien");
        }
        return resultado;
    }
    
    public void actualizarProducto(Producto producto){
        if(!repositorio.existeCodigo(producto.getCodigo())){
            throw new IllegalArgumentException("El producto que intenta actualizar no existe.");
        }
        
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del producto no puede ir vacío.");
        }
        
        if (producto.getCodigo() == null || producto.getCodigo().trim().isEmpty()){
            throw new IllegalArgumentException("El codigo del producto no puede estar vacío.");
        }
        
        if (producto.getPrecioBase() <= 0){
            throw new IllegalArgumentException("El precio base debe ser mayor a cero.");
        }
        
        if (producto.getCantidadDisponible() < 0){
            throw new IllegalArgumentException("La cantidad disponible no puede ser negativa");
        }
        
        repositorio.eliminarPorCodigo(producto.getCodigo());
        repositorio.guardar(producto);
    }
    
    public void eliminarProducto(String codigo){
        if(!repositorio.existeCodigo(codigo)){
            throw new IllegalArgumentException("Error. Un producto ya tiene ese codigo asignado.");
        }
        
        repositorio.eliminarPorCodigo(codigo);
    }
    
    public int obtenerCantidadProductos(){
       return listarProductos().size();
    }
    
    public double calcularValorTotalInventario(){
        double total = 0;
        for (Producto producto : listarProductos()) {
            double precioFinal = producto.calcularPrecioFinal();
            total += producto.calcularValorEnInventario(precioFinal);
        }
        return total;
    }
}
