public abstract class Cuenta {
    private String numero;
    private String titular;
    private long saldo;
public Cuenta (String numero, String titular, long saldo_Inicial) {
    this.numero =numero;
    this.titular = titular;
    this.saldo = saldo_Inicial;

}
    public String getNumero() {
        return numero;
    }

    public String getTitular(){
        return titular;
    }

    public long getSaldo() {
        return saldo;
    }

    public void depositar (long monto){
        if (monto <= 0 ) {
            throw new IllegalArgumentException("monto invalido");
            }
           saldo= saldo + monto;

    }


    public void retirar(long monto){
        if (monto <= 0) {
            throw new IllegalArgumentException("monto invalido");
            }
            long descuento= calcularDescuento(monto);
            saldo = saldo - descuento;
        
    }
    protected abstract long calcularDescuento(long monto);


}   
