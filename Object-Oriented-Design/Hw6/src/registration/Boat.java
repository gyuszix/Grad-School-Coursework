package registration;

public class Boat extends AbstractVehicle {

  private static final int MAX_PASSENGERS = 10;

  public Boat(String make, int year, double purchasePrice) {
    super(make, year, purchasePrice, MAX_PASSENGERS);
  }

  public String toString() {
    return "BOAT: " + getMake() + " Year(" + getProductionYear()
        + ") Price = $" + String.format("%.2f", getPurchasePrice());
  }

}
