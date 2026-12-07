## Caso propuesto

Una empresa de mensajería desea implementar un sistema para gestionar los envíos realizados a sus clientes y calcular el costo correspondiente a cada servicio.

Todos los envíos tienen un código de seguimiento, el nombre del destinatario, el peso del paquete y una tarifa por kilogramo. El costo base de un envío se obtiene multiplicando el peso del paquete por la tarifa establecida.

La empresa ofrece dos modalidades de envío:
- Los envíos estándar incluyen un cargo fijo por manipulación.
- Los envíos express incluyen un recargo porcentual debido a la atención prioritaria y al menor tiempo de entrega.

Cada envío debe estar asociado a una orden que permita consultar el costo total del servicio. La empresa también puede aplicar un descuento promocional sobre el costo previamente calculado.

### **Desarrollo del caso**
El sistema debe permitir registrar envíos estándar y express, calcular su costo de acuerdo con la modalidad seleccionada y almacenar las órdenes realizadas.

También debe ser posible calcular el costo de una orden sin descuento promocional o considerando un porcentaje de descuento.

La empresa necesita consultar la información de los envíos y conocer el costo individual y acumulado de las órdenes registradas.

### **Reglas del negocio**

1. Cada envío debe tener un código de seguimiento único.
2. El peso del paquete y la tarifa por kilogramo deben ser mayores que cero.
3. El costo base se obtiene multiplicando el peso del paquete por la tarifa por kilogramo.
4. Los envíos estándar deben incluir un cargo fijo por manipulación.
5. Los envíos express deben incluir un recargo porcentual sobre el costo base.
6. Cada orden debe tener un identificador único y estar asociada a un envío.
7. El descuento promocional es opcional y debe aplicarse sobre el costo calculado del envío.
8. Los porcentajes de recargo y descuento deben encontrarse entre 0 y 100.

### **Resultado esperado**

Como primera parte del desarrollo, el estudiante deberá elaborar el diagrama de clases de la solución, identificando las clases, atributos, métodos y relaciones necesarias para representar el caso. A partir de este diseño, deberá implementar el proyecto en Java.

Desde la clase principal se deben registrar, como mínimo, dos envíos estándar y dos envíos express, así como crear una orden asociada a cada envío. Los objetos deberán almacenarse en una colección y procesarse para mostrar su información y calcular el costo correspondiente
según su modalidad.

Asimismo, se deberá mostrar el costo de al menos una orden sin descuento y con descuento promocional. Finalmente, el programa deberá calcular y mostrar el monto acumulado de todas las órdenes registradas.


```mermaid

    classDiagram 

        class OrderManager {
            -List<Order> orders
            +addOrder(order: Order): void
        }

        class Order {
            -Shippment shipment
            +calculateCost(): double
            +calculateCost(discount: double): double
        }

        class Shippment {
            -int id
            -double weight
            -double rate
            -String recipientCustomer
            +calculateCost(): double
        }

        class StandardShipment {
            -double handlingCharge
            +calculateCost(): double
        }

        class ExpressShipment {
            -double expressSurcharge
            +calculateCost(): double
        }

        Shippment <|-- StandardShipment :extends
        Shippment <|-- ExpressShipment :extends
        Shippment <-- Order :has
        OrderManager o--> Order :manages

```