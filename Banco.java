import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
public class Banco {
    private Map<String, Cuenta > cuentas = new HashMap<>();
    private List<String> rechazadas = new ArrayList<>();

public void crearCuenta(Cuenta cuenta){
    if (cuentas.containsKey(cuenta.getNumero())){
        throw new IllegalArgumentException(
            "La cuenta ya existe"
        );
    }
    cuentas.put(cuenta.getNumero(), cuenta);
}
public Cuenta buscarCuenta(String numero) {
    Cuenta cuenta = cuentas.get(numero);
    if (cuenta == null){
        throw new IllegalArgumentException(
            "La cuenta no existe"
        );

    }
    return cuenta;
}
public void depositar (String numero, long monto) {
    Cuenta cuenta = buscarCuenta(numero);
    cuenta.depositar(monto);
}
public void retirar (String numero, long monto){
    Cuenta cuenta = buscarCuenta(numero);
    cuenta.retirar(monto);
}
public void transferir(String origen, String destino, long monto){
    Cuenta cuentaOrigen = buscarCuenta(origen);
    Cuenta cuentaDestino = buscarCuenta(destino);
    cuentaOrigen.retirar(monto);
    cuentaDestino.depositar(monto);
}

//Codigo que ejecuta las operaciones
private void validarCantidadPartes(String[] partes, int cantidadEsperada) {
    if (partes.length != cantidadEsperada){
        throw new IllegalArgumentException("instruccion invalida");
    }
}
public void imprimirReporte() {
    List<Cuenta> ordenadas = new ArrayList<>(cuentas.values());
    //Ordenar las cuentas de mayor a menor, si no seria al contrario
    ordenadas.sort((a,b)-> Long.compare(b.getSaldo(), a.getSaldo()));
    System.out.println("SALDOS");
    for(Cuenta cuenta : ordenadas){

        System.out.println(
            cuenta.getNumero() +" " +
            cuenta.getTitular() + " " +
            cuenta.getSaldo()
        );
    }
    //Reporte de operaciones Rechazadas
    System.out.println();
    System.out.println("RECHAZADAS (" + rechazadas.size() + ")");
    for (String rechazo : rechazadas) {
        System.out.println(rechazo);
    }
}
public void ejecutarOperacion(String linea, int numeroLinea){

    try {
        if(linea == null || linea.isBlank()){
            throw new IllegalArgumentException("Instruccion Vacia");
        }
    String [] partes = linea.split ("\\s+");
    String operacion = partes [0].toUpperCase();

    //Switch
    switch (operacion) {
        case "CREAR":
            //Valida que la cantidad de partes concuerde con cada los espacios de la lista
            validarCantidadPartes(partes, 5);
            String tipo = partes[1];
            String numero = partes[2];
            String titular = partes[3];
            long saldoInicial = Long.parseLong(partes[4]);
            if (saldoInicial <=0){
                throw new IllegalArgumentException("Monto Invalido");

            }
            Cuenta nuevaCuenta = FabricaCuentas.crear(tipo, numero, titular, saldoInicial);

            crearCuenta(nuevaCuenta);

                 break;

        case "DEPOSITAR":
              //Valida que la cantidad de partes concuerde con cada los espacios de la lista
            validarCantidadPartes(partes, 3);
            String numeroDeposito = partes [1].toUpperCase();
            long montoDeposito = Long.parseLong(partes [2]);

            depositar(numeroDeposito, montoDeposito);

            break;

        case "RETIRAR":
              //Valida que la cantidad de partes concuerde con cada los espacios de la lista
            validarCantidadPartes(partes, 3);
            String numeroRetiro = partes[1];
            long montoRetiro = Long.parseLong(partes[2]);
            retirar (numeroRetiro, montoRetiro);
            break;

        case "TRANSFERIR":
            //Valida que la cantidad de partes concuerde con cada los espacios de la lista
            validarCantidadPartes(partes, 4);
             String origen = partes[1];
            String destino = partes[2];
            long montoTransferencia = Long.parseLong(partes[3]);
            
            transferir (origen, destino, montoTransferencia);
            break;

        default:
            throw new IllegalArgumentException("Operacion Desconocida");
    }

} catch(NumberFormatException e){
    rechazadas.add(
        "Línea " + numeroLinea + ": " + linea + " -> Monto Invalido");
        

} catch (IllegalArgumentException e) {
    rechazadas.add(
        "Línea " + numeroLinea + ": " + linea + " -> " + e.getMessage()
            );
           
           
        }
}
}

