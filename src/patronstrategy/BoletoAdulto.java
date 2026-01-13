package patronstrategy;

public class BoletoAdulto extends Boleto {

    @Override
    public double getPrecioBase() {
        return 15.0;
    }

    @Override
    public String getDescripcionCategoria() {
        return "Boleto Adulto";
    }
}
