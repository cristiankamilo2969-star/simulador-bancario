public class Pruebas {
    public static void main (String[] args){
        probarCuentaAhorros();
        probarSaldoInsuficiente();
        probarCuentaCorriente();
        probarLimiteSobregiro();
        probarSobregiroExcedido();
        probarTransferenciaFallida();
        probarCuentaCDT();
    } 

        public static void probarCuentaAhorros() {
            Cuenta cuenta = new CuentaAhorros ("A1", "Ana", 100000);
            cuenta.retirar(30000);
            if (cuenta.getSaldo() == 70000) {
                System.out.println("Prueba de ahorros exitosa");

            } else {
                throw new AssertionError("Error en la prueba de ahorros");

            }
            
        }
        public static void probarSaldoInsuficiente(){
            Cuenta cuenta = new CuentaAhorros("A2", "Carlos", 100000);
            try {
                cuenta.retirar(150000);
                throw new AssertionError("El retiro debio ser rechazado");

            } catch (IllegalArgumentException e) {
                if (cuenta.getSaldo()== 100000) {
                    System.out.println("Prueba de saldo insuficiente exitosa");
                    } else {
                        throw new AssertionError("El saldo no debio cambiar");
                    }
            }
        }
        public static void probarCuentaCorriente(){
            Cuenta cuenta = new CuentaCorriente("C1", "Luis", 100000);
            cuenta.retirar(30000);
            if (cuenta.getSaldo() == 68000){
                
                System.out.println("Prueba de cuenta corriente exitosa");
            }else {
                throw new AssertionError("Error en la comision de la cuenta corriente");
            }
        }
        public static void probarLimiteSobregiro() {
            Cuenta cuenta = new CuentaCorriente("C2", "Pedro", 100000);
            cuenta.retirar(598000);

            if (cuenta.getSaldo() == -500000){

            System.out.println ("Prueba de limite de sobregiro exitosa");

        
            } else {

                throw new AssertionError("Error en el limite de sobregiro");
            }

        }

        public static void probarSobregiroExcedido() {

            Cuenta cuenta = new CuentaCorriente("C3", "Maria", 100000);
            
            try {

                cuenta.retirar (598001);
                throw new AssertionError ("El retiro debio ser rechazado");
                
            } catch (IllegalArgumentException e) {
                
                if (cuenta.getSaldo() == 100000) {

                    System.out.println("Prueba de sobregiro excedido exitosa");

                } else {

                    throw new AssertionError("El saldo no debio cambiar");
                }
            }
        }
        public static void probarTransferenciaFallida() {
            Banco banco = new Banco();
            Cuenta origen = new CuentaAhorros("A1", "Ana", 100000);
            Cuenta destino = new CuentaCorriente("A2", "Luis", 50000);

            banco.crearCuenta(origen);
            banco.crearCuenta(destino);

            try {

                banco.transferir("A1", "A2", 150000);

                throw new AssertionError("La transferencia debio ser rechazada");
                
            } catch (IllegalArgumentException e) {
                if (origen.getSaldo() == 100000 && destino.getSaldo() == 50000) {

                    System.out.println ("Prueba de transferencia fallida exitosa");

                } else {

                    throw new AssertionError("Los saldos no debieron cambiar");
                }
            }


        }
         
        public static void probarCuentaCDT(){

            Cuenta cuenta = new CuentaCDT("CD1", "Laura", 100000);
            try {

                cuenta.retirar(20000);
                throw new AssertionError("El CDT no debio permitir el retiro");

            } catch (IllegalArgumentException e) {
                if (cuenta.getSaldo() == 100000) {

                    System.out.println ("Prueba de cuenta CDT exitosa");

                } else {

                    throw new AssertionError("El saldo no debio cambiar");
                }
            }
        }
        }
        

        

    
    

