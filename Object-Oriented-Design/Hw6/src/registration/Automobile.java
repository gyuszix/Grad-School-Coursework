package registration;

public class Automobile extends AbstractVehicle {

  private static final int MAX_PASSENGERS = 5;

  public Automobile(String make, int year, double purchasePrice) {
    super(make, year, purchasePrice, MAX_PASSENGERS);
  }

  public String toString() {
    return "AUTO: " + getMake() + " Year(" + getProductionYear()
        + ") Price = $" + String.format("%.2f", getPurchasePrice());
  }
}
