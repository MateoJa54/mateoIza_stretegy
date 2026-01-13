package patronstrategy;

public class ImpuestoEstandar implements ImpuestoStrategy {

    @Override
    public double calcularImpuesto(double precioBase) {
        // Impuesto del 12%
        return precioBase * 0.12;
    }
}
