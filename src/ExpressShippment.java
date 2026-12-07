public class ExpressShippment extends Shipment {
    private double expressSurcharge;

    public ExpressShippment(int id, double weight, double rate, String recipientCustomer, double expressSurcharge) {
        super(id, weight, rate, recipientCustomer);
        this.expressSurcharge = expressSurcharge;
    }

    public double getExpressSurcharge() {
        return expressSurcharge;
    }

    public void setExpressSurcharge(double expressSurcharge) {
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() * (1 + expressSurcharge);
    }

}
