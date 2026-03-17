package Problema2;

public class PeriodoCosecha {

    private float cantidadCosechada;
    private String temporada;

    public PeriodoCosecha(String temporada, float cantidadEstimadaPorHectarea) {

        this.temporada = temporada;
        this.cantidadCosechada = cantidadEstimadaPorHectarea;
    }

    public float calcularProduccionTotal(float extension) {
        return extension * cantidadCosechada;
    }

    public float obtenerCostoTotalPeriodo(float extension, float costoProduccion) {
        return calcularProduccionTotal(extension) * costoProduccion;
    }

    public float obtenerGananciasEstimadas(float extension, float precioVenta, float costoProduccion) {

        float ingreso = calcularProduccionTotal(extension) * precioVenta;

        return ingreso - obtenerCostoTotalPeriodo(extension, costoProduccion);
    }

    public String getTemporada() {
        return temporada;
    }

    public float getCantidadEstimadaPorHectarea() {
        return cantidadCosechada;
    }

    @Override
    public String toString() {

        return "Temporada: " + temporada +
                "\nCantidad estimada por hectarea: " + cantidadCosechada;
    }
}
