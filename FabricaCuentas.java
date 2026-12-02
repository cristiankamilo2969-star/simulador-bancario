public class FabricaCuentas {

    public static Cuenta crear(String tipo, String numero, String titular, long saldoInicial) {
        if (tipo.equals("AHORROS")){

            return new CuentaAhorros(numero, titular, saldoInicial);
            
        } else if (tipo.equals("CORRIENTE")) {

            return new CuentaCorriente(numero, titular, saldoInicial);

        } else if (tipo.equals("CDT")){
            return new CuentaCDT(numero,titular, saldoInicial);
        }else {

            throw new IllegalArgumentException("Tipo de cuenta invalido");
        }
    }
    
}
