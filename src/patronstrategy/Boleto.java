package patronstrategy;

public abstract class Boleto {
    private ImpuestoStrategy estrategiaImpuesto;

    public void setEstrategiaImpuesto(ImpuestoStrategy estrategiaImpuesto) {
        this.estrategiaImpuesto = estrategiaImpuesto;
    }

    // Precio base definido por cada categoría
    public abstract double getPrecioBase();

    public abstract String getDescripcionCategoria();

    public double calcularPrecioFinal() {
        double precioBase = getPrecioBase();
        double impuesto = 0.0;

        if (estrategiaImpuesto != null) {
            impuesto = estrategiaImpuesto.calcularImpuesto(precioBase);
        }

        return precioBase + impuesto;
    }
}
