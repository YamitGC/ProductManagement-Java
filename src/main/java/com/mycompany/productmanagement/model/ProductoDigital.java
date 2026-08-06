/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productmanagement.model;

/**
 *
 * @author Coder
 */
public class ProductoDigital extends Producto{
    private double tamanioArchivo;
    private String formato;
    
    public ProductoDigital(String codigo, String nombre, double precioBase, int cantidadDisponible, boolean activo, double tamanioArchivo, String formato){
    
       super(codigo, nombre, precioBase, cantidadDisponible, activo);
       setTamanioArchivo(tamanioArchivo);
       setFormato(formato);
    }
    
    @Override
    public double calcularPrecioFinal(){
        double descuentoDiez = getPrecioBase() * 0.10;
        double descuentoCinco = getPrecioBase() * 0.05;
        if(tamanioArchivo > 5){
        
            return getPrecioBase() - descuentoCinco;
        } else {
        
            return getPrecioBase() - descuentoDiez;
        }
    }
    
    public double getTamanioArchivo(){
        return tamanioArchivo;
    }
    
    public void setTamanioArchivo(double tamanioArchivo) {
        if (tamanioArchivo <= 0) {
            throw new IllegalArgumentException("El tamaño del archivo debe ser mayor que cero.");
        }
        this.tamanioArchivo = tamanioArchivo;
    }
    
    public String getFormato(){
       return formato;
    }
    
    public void setFormato(String formato) {
        if (formato == null || formato.trim().isEmpty() ) {
            throw new IllegalArgumentException("El formato no puede estar vacío.");
        }
        this.formato = formato;
    }
       
}
