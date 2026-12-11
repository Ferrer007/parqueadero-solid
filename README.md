# Sistema de Parqueadero El Parque

## Descripción del proyecto

Este proyecto consiste en refactorizar un sistema de parqueadero desarrollado en Java, aplicando los cinco principios SOLID para mejorar la organización, el mantenimiento y la facilidad de agregar nuevas funcionalidades, sin cambiar el comportamiento original del programa.

## Parte 1. Análisis de los principios SOLID

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|---|---|---|---|
| SRP - Responsabilidad única | ParqueaderoService: registrarEntrada(), registrarSalida(), cerrarCaja(), generarReporteMensual() y enviarCorreoPromocional() | La clase tiene demasiadas responsabilidades, como registrar vehículos, calcular tarifas, procesar pagos, imprimir tiquetes y generar reportes. | Modificar los tiquetes, los pagos o los reportes sin afectar otras funcionalidades. |
| OCP - Abierto/cerrado | ParqueaderoService: registrarEntrada(), registrarSalida() y generarReporteMensual() | Utiliza condicionales if y switch para determinar los cupos, las tarifas, los medios de pago y los tipos de vehículos del reporte. | Agregar nuevos vehículos o medios de pago sin modificar los métodos existentes. |
| LSP - Sustitución de Liskov | Bicicleta: getPlaca(). ClienteMensualidad: pagar(). | Las clases hijas lanzan UnsupportedOperationException al utilizar métodos heredados. Esto obliga a comprobar el tipo de objeto mediante instanceof. | Utilizar diferentes tipos de vehículos y clientes sin realizar comprobaciones especiales. |
| ISP - Segregación de interfaces | OperacionesParqueadero, Taquillero y Administrador. | La interfaz obliga a implementar métodos que algunos roles no necesitan. Algunos métodos están vacíos y otros lanzan excepciones. | Agregar o modificar roles sin obligarlos a implementar operaciones que no les corresponden. |
| DIP - Inversión de dependencias | ParqueaderoService: atributos repositorio y notificador. | La clase crea directamente objetos de RepositorioMemoria y NotificadorCorreo, dependiendo de clases concretas. | Cambiar el sistema de almacenamiento o el medio de notificación sin modificar el servicio. |

## Parte 2. Refactorización

### ISP - Principio de segregación de interfaces

Se dividió la interfaz OperacionesParqueadero en dos interfaces:
OperacionesTaquilla y OperacionesAdmin.

La clase Taquillero implementa únicamente las operaciones de entrada
y salida de vehículos, mientras que la clase Administrador implementa
las operaciones de cierre de caja, reporte mensual y envío de correos
promocionales.

Con este cambio se eliminaron los métodos que no correspondían a
cada rol.

Se compiló y ejecutó el programa, comprobando que la salida sigue
siendo idéntica a la original.


### DIP - Principio de inversión de dependencias

Se crearon las interfaces Repositorio y Notificador, las cuales
son implementadas por RepositorioMemoria y NotificadorCorreo.

Se modificó ParqueaderoService para recibir estas dependencias
mediante su constructor, en lugar de crear los objetos directamente
dentro de la clase.

Los objetos se crean en Main y se entregan al servicio.

Con este cambio se reduce la dependencia entre las clases y se
facilita cambiar el almacenamiento o el medio de notificación.

Se compiló y ejecutó el programa, comprobando que la salida sigue
siendo idéntica a la original.


### LSP - Principio de sustitución de Liskov

Se modificó la clase Vehiculo para utilizar un identificador
general que sirve tanto para las placas de carros y motos
como para las fichas de las bicicletas.

También se modificaron las clases Cliente y ClienteMensualidad
para que cada cliente determine el valor que debe pagar,
sin generar excepciones.

Se eliminaron las validaciones instanceof de ParqueaderoService,
utilizando los métodos de las clases correspondientes.

Con estos cambios, las clases hijas pueden utilizarse en lugar
de sus clases padre sin afectar el funcionamiento del sistema.

Se compiló y ejecutó el programa, comprobando que la salida
sigue siendo idéntica a la original.


### SRP - Principio de responsabilidad única

Se separaron las responsabilidades que estaban concentradas
en la clase ParqueaderoService.

Se crearon las siguientes clases:

- ImpresoraTiquetes: encargada de imprimir los tiquetes de
  entrada y salida.
- Caja: encargada de gestionar los pagos y el cierre de caja.
- ReporteMensual: encargada de generar el reporte mensual.

ParqueaderoService se encarga de coordinar las operaciones
del parqueadero y delegar las responsabilidades a las
clases correspondientes.

Las nuevas dependencias se reciben mediante el constructor
y se crean desde Main.

Con estos cambios se mejora la organización del código
y se facilita su mantenimiento.

Se compiló y ejecutó el programa, comprobando que la salida
sigue siendo idéntica a la original.


### OCP - Principio abierto/cerrado

Se crearon las clases TipoVehiculo y MedioPago para configurar
las tarifas, capacidades y medios de pago del parqueadero.

Se eliminaron los condicionales que dependían directamente
de los tipos de vehículos y medios de pago.

Se modificaron las clases ParqueaderoService, Caja y
ReporteMensual para trabajar con listas de objetos.

Los tipos de vehículos y medios de pago se configuran
desde Main.

Con estos cambios se pueden agregar nuevos tipos de vehículos
y medios de pago sin modificar la lógica existente.

Se compiló y ejecutó el programa, comprobando que la salida
sigue siendo idéntica a la original.

## Parte 3 - Extensión del sistema

### Nuevo tipo de vehículo: Camioneta

Se creó la clase Camioneta, que hereda de la clase Vehiculo.

Se configuró una tarifa de $5.000 por hora o fracción
y una capacidad máxima de un vehículo.

La configuración se realizó desde Main, sin modificar
la lógica de ParqueaderoService ni ReporteMensual.

### Nuevo medio de pago: Daviplata

Se agregó Daviplata utilizando la clase MedioPago.

Este medio de pago no tiene recargo y su primera
referencia es DAVIPLATA-2001.

No fue necesario modificar la clase Caja.

### Verificación de las nuevas funcionalidades

Se agregó el escenario del cliente Jorge Perez con
la camioneta de placa JKL321.

- Hora de entrada: 13:00.
- Hora de salida: 15:30.
- Tiempo facturado: 3 horas.
- Valor del pago: $15.000.
- Medio de pago: Daviplata.
- Referencia: DAVIPLATA-2001.
- Total del cierre de caja: $30.654.
- Camionetas en el reporte mensual: 1.
- Ingresos del reporte mensual: $30.654.

La compilación y ejecución fueron exitosas.

Se comprobó que es posible extender el sistema sin
modificar la lógica existente, aplicando el principio OCP.


### Verificación de capacidad máxima

Se realizó una prueba temporal intentando registrar
una segunda camioneta mientras el único cupo estaba ocupado.

El sistema rechazó correctamente la entrada y mostró
el mensaje "No hay cupo para CAMIONETA (TEST01)".

También se comprobó que el cupo vuelve a estar disponible
cuando la primera camioneta sale.

La prueba temporal fue eliminada para conservar
el escenario solicitado en el taller.

## Tecnologías utilizadas

- Java.
- Visual Studio Code.
- Git.
- GitHub.

## Verificación inicial

Se compiló y ejecutó el código original correctamente. La salida obtenida se comparó con el archivo salida-esperada.txt y no se encontraron diferencias en el contenido, normalizando los saltos de línea.