package registration;

public class Motorcycle extends AbstractVehicle{

  private static final int MAX_PASSENGERS = 2;

  public Motorcycle(String make, int year, double purchasePrice) {
    super(make, year, purchasePrice, MAX_PASSENGERS);
  }

  public String toString() {
    return "MOTORCYCLE: " + getMake() + " Year(" + getProductionYear()
        + ") Price = $" + String.format("%.2f", getPurchasePrice());
  }
}
