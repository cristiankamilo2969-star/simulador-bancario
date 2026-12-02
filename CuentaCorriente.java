public class CuentaCorriente extends Cuenta{
    private static final long COMISION = 2000;
    private static final long LIMITE_SOBREGIRO = -500000;

    public CuentaCorriente(String numero, String titular, long saldo_Inicial) {
        super(numero,titular, saldo_Inicial);    
    }

    @Override 

    protected long calcularDescuento(long monto) {

        long total = monto + COMISION;

        if (getSaldo()- total < LIMITE_SOBREGIRO){
            throw new IllegalArgumentException
            ("Supera el cupo de sobregiro"                
            );        

    }
    
    return total;


}

}
