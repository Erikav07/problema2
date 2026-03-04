package Problema2;

public class PeriodoCosecha {
    private float cantidadadCosechada;
    private String temporada;
    private Fruta Fruta;

    public PeriodoCosecha(String temporada,
                          float cantidadEstimadaPorHectarea,
                          Fruta Fruta) {

        this.temporada = temporada;
        this.cantidadadCosechada = cantidadEstimadaPorHectarea;
        this.Fruta = Fruta;
    }

    public float calcularProduccionTotal() {
        return Fruta.getExtension() * cantidadadCosechada;
    }

    public float obtenerCostoTotalPeriodo() {
        return calcularProduccionTotal() *
                Fruta.getCostoProduccion();
    }

    public float obtenerGananciasEstimadas() {
        float ingreso = calcularProduccionTotal() *
                Fruta.getPrecioVenta();
        return ingreso - obtenerCostoTotalPeriodo();
    }

    public String getTemporada() {
        return temporada;
    }

    public float getCantidadEstimadaPorHectarea() {
        return cantidadadCosechada;
    }

    public Fruta getFruta() {
        return Fruta;
    }

    @Override
    public String toString() {
        return "Temporada: " + temporada +
                "\nProducción total: " + calcularProduccionTotal() +
                "\nCosto total: " + obtenerCostoTotalPeriodo() +
                "\nGanancia estimada: " + obtenerGananciasEstimadas();
    }


}
