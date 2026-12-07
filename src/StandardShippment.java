public class StandardShippment extends Shipment {
    private double handlingCharge;

    public StandardShippment(int id, double weight, double rate, String recipientCustomer, double handlingCharge) {
        super(id, weight, rate, recipientCustomer);
        this.handlingCharge = handlingCharge;
    }

    public double getHandlingCharge() {
        return handlingCharge;
    }

    public void setHandlingCharge(double handlingCharge) {
        this.handlingCharge = handlingCharge;
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() + handlingCharge;
    }

}
