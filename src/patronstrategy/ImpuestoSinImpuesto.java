package patronstrategy;

public class ImpuestoSinImpuesto implements ImpuestoStrategy {

    @Override
    public double calcularImpuesto(double precioBase) {
        // Sin impuestos
        return 0.0;
    }
}
