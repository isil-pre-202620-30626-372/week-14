public class Shipment {
    private int id;
    private double weight;
    private double rate;
    private String recipientCustomer;

    public Shipment(int id, double weight, double rate, String recipientCustomer) {
        this.id = id;
        this.weight = weight;
        this.rate = rate;
        this.recipientCustomer = recipientCustomer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getRecipientCustomer() {
        return recipientCustomer;
    }

    public void setRecipientCustomer(String recipientCustomer) {
        this.recipientCustomer = recipientCustomer;
    }

    public double calculateCost() {
        return weight * rate;
    }
    
}