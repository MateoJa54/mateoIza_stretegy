package patronstrategy;

public class OficinaBoletos {

    public static void main(String[] args) {
        // Estrategias de impuesto disponibles
        ImpuestoStrategy impuestoEstandar = new ImpuestoEstandar();
        ImpuestoStrategy impuestoReducido = new ImpuestoReducido();
        ImpuestoStrategy impuestoSinImpuesto = new ImpuestoSinImpuesto();

        // Crear boletos según categorías
        Boleto boletoNino = new BoletoNino();
        Boleto boletoAdulto = new BoletoAdulto();
        Boleto boletoMayor = new BoletoMayor();

        System.out.println("== Boletos con impuesto estándar (12%) ==");
        boletoNino.setEstrategiaImpuesto(impuestoEstandar);
        boletoAdulto.setEstrategiaImpuesto(impuestoEstandar);
        boletoMayor.setEstrategiaImpuesto(impuestoEstandar);

        imprimirDetalle(boletoNino);
        imprimirDetalle(boletoAdulto);
        imprimirDetalle(boletoMayor);

        System.out.println();

        System.out.println("== Cambio de estrategia: impuesto reducido (8%) para niños y mayores ==");
        boletoNino.setEstrategiaImpuesto(impuestoReducido);
        boletoMayor.setEstrategiaImpuesto(impuestoReducido);

        imprimirDetalle(boletoNino);
        imprimirDetalle(boletoMayor);

        System.out.println();

        System.out.println("== Promoción especial: sin impuestos para todos ==");
        boletoNino.setEstrategiaImpuesto(impuestoSinImpuesto);
        boletoAdulto.setEstrategiaImpuesto(impuestoSinImpuesto);
        boletoMayor.setEstrategiaImpuesto(impuestoSinImpuesto);

        imprimirDetalle(boletoNino);
        imprimirDetalle(boletoAdulto);
        imprimirDetalle(boletoMayor);

        System.out.println();

        System.out.println("== Ejemplo usando la edad para elegir categoría ==");
        int edadCliente = 70;
        Boleto boletoPorEdad = BoletoFactory.crearBoletoPorEdad(edadCliente);
        boletoPorEdad.setEstrategiaImpuesto(impuestoEstandar);
        System.out.println("Edad cliente: " + edadCliente);
        imprimirDetalle(boletoPorEdad);
    }

    private static void imprimirDetalle(Boleto boleto) {
        double precioBase = boleto.getPrecioBase();
        double precioFinal = boleto.calcularPrecioFinal();
        System.out.println(boleto.getDescripcionCategoria() +
                " | Precio base: $" + precioBase +
                " | Precio final: $" + precioFinal);
    }
}
