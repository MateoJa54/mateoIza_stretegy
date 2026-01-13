package patronstrategy;

public class ImpuestoReducido implements ImpuestoStrategy {

    @Override
    public double calcularImpuesto(double precioBase) {
        // Impuesto del 8%
        return precioBase * 0.08;
    }
}
