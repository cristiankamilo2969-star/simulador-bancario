public class CuentaCDT extends Cuenta{

    public CuentaCDT(String numero, String titular, long saldo){
        super(numero,titular,saldo);
    }
    @Override 
    
    protected long calcularDescuento(long monto) {
        throw new IllegalArgumentException("El CDT no permite retiros");

    }
    
}
