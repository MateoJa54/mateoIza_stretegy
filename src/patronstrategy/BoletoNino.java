package patronstrategy;

public class BoletoNino extends Boleto {

    @Override
    public double getPrecioBase() {
        return 10.0;
    }

    @Override
    public String getDescripcionCategoria() {
        return "Boleto Niño (menor de 16 años)";
    }
}
