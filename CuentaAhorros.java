public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(String numero, String titular, long saldoInicial){
        super(numero, titular, saldoInicial);
    }
    
    @Override 
    protected long calcularDescuento(long monto) {
        if (monto> getSaldo()){
            throw new IllegalArgumentException("Saldo insuficiente");

        }
        return monto;
    }
}
