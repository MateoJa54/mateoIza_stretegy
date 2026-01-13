package patronstrategy;

public class BoletoFactory {

    public static Boleto crearBoletoPorEdad(int edad) {
        if (edad < 16) {
            return new BoletoNino();
        } else if (edad > 65) {
            return new BoletoMayor();
        } else {
            return new BoletoAdulto();
        }
    }
}
