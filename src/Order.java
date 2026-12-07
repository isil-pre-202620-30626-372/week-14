 public class Order {
    private Shipment shipment;

    public Order(Shipment shipment) {
        this.shipment = shipment;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    public double calculateTotalCost() {
        return shipment.calculateCost();
    }

    public double calculateTotal(double discount) {
        return calculateTotalCost()* (1 - discount);
     
    }

}
