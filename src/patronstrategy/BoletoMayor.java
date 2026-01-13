package patronstrategy;

public class BoletoMayor extends Boleto {

    @Override
    public double getPrecioBase() {
        return 12.0;
    }

    @Override
    public String getDescripcionCategoria() {
        return "Boleto Persona Mayor (mayor de 65 años)";
    }
}
