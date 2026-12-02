public class Main {

    public static void main(String[] args) {

        Banco banco = new Banco();
        //Arreglo de operaciones
        String[] operaciones = {
            "CREAR AHORROS A1 Ana 100000",
            "CREAR CORRIENTE C1 Luis 50000",
            "DEPOSITAR A1 50000",
            "RETIRAR A1 200000",            
            "TRANSFERIR C1 A1 300000",
            "RETIRAR C1 100000",
            "RETIRAR C1 200000",
            "DEPOSITAR X9 10000",
            "DEPOSITAR A1 -5000",
            "CREAR CDT CD1 Laura 200000",
            "DEPOSITAR CD1 50000",
            "RETIRAR CD1 100000"
        };
        //El ciclo ejecuta todas las operaciones
         for (int i=0;i< operaciones.length; i++){
            banco.ejecutarOperacion(operaciones[i], i+ 1);
        }
         
           banco.imprimirReporte();

    }

}