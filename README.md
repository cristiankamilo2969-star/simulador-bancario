## Descripción

Simulador de cuentas bancarias desarrollado en Java
El programa permite crear cuentas, realizar depósitos,
retiros y transferencias, y generar un reporte de saldos
y operaciones rechazadas.

## Tecnologías utilizadas

- Java 21 (JDK 21.0.13.1).
- Visual Studio Code.
- Librería estándar de Java.
- Programación orientada a objetos.

## Tipos de cuenta

- Ahorros: no permite saldos negativos ni cobra comisión.
- Corriente: cobra una comisión de 2000 COP por retiro
  y permite un sobregiro hasta -500000 COP.
- CDT: permite depósitos, pero no permite retiros.

## Instrucciones de ejecución

Abrir una terminal dentro de la carpeta del proyecto.

Compilar los archivos:

```bash
javac *.java
```

Ejecutar el programa:

```bash
java Main
```

Ejecutar las pruebas unitarias:

```bash
java Pruebas
```

## Estructura del proyecto

- Main.java: contiene las operaciones del simulador.
- Banco.java: administra las cuentas y las operaciones.
- Cuenta.java: clase abstracta que define los atributos
  y comportamientos comunes de las cuentas.
- CuentaAhorros.java: reglas de la cuenta de ahorros.
- CuentaCorriente.java: reglas de la cuenta corriente.
- CuentaCDT.java: reglas de la cuenta CDT.
- FabricaCuentas.java: construcción de los tipos de cuenta.
- Pruebas.java: pruebas unitarias del simulador.

## Decisiones de desarrollo

- Se utilizó long para representar montos enteros en COP.
- Se utilizó HashMap para almacenar y buscar las cuentas.
- Las operaciones se almacenan en un arreglo de String.
- Se utilizó ArrayList para registrar operaciones rechazadas.
- Se implementó el manejo de excepciones para continuar
  la ejecución cuando una operación es inválida.
- No se permiten números de cuenta duplicados.
- El saldo inicial debe ser mayor a cero.
- Los nombres de los titulares se representan con una palabra.
- Las operaciones y los tipos de cuenta aceptan mayúsculas
  y minúsculas.
- Se implementó una fábrica de cuentas para incorporar
  nuevos tipos sin modificar la clase Banco.

## Pruebas unitarias

Se implementaron siete pruebas sin librerías externas:

1. Retiro exitoso de una cuenta de ahorros.
2. Retiro rechazado por saldo insuficiente.
3. Retiro de cuenta corriente con comisión.
4. Límite exacto de sobregiro de -500000 COP.
5. Retiro que supera el límite de sobregiro.
6. Transferencia fallida sin modificar los saldos.
7. Retiro rechazado de una cuenta CDT.

## Autor

CRISTIAN CAMILO RINCON