package Problema2;

import java.util.ArrayList;

public class Fruta {
    private String nombre;
    private float extension;
    private float costoProduccion;
    private float precioVenta;
    private ArrayList<PeriodoCosecha> periodos;

    public Fruta(String nombre, float extension, float costoProduccion, float precioVenta){
        this.nombre = nombre;
        this.extension = extension;
        this.costoProduccion = costoProduccion;
        this.precioVenta = precioVenta;
        this.periodos = new ArrayList<>();
    }
    public void agragarPeriodo(PeriodoCosecha periodo) {
        periodos.add(periodo);
    }
    public void eliminarPeriodo(PeriodoCosecha periodo) {
        periodos.remove(periodo);
    }

    public ArrayList<PeriodoCosecha> obtenerPeriodos() {
        return periodos;
    }

    public String getNombre() {
        return nombre;
    }

    public float getExtension() {
        return extension;
    }

    public float getCostoProduccion() {
        return costoProduccion;
    }

    public float getPrecioVenta() {
        return precioVenta;
    }

    @Override
    public String toString() {
        return "Fruta: " + nombre +
                "\nExtensión: " + extension +
                "\nCosto producción/Ton: " + costoProduccion +
                "\nPrecio venta/Ton: " + precioVenta;
    }

}
