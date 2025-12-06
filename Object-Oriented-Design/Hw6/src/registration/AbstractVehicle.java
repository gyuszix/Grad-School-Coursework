package registration;

public abstract class AbstractVehicle implements IVehicle{

  private final String make;
  private final int productionYear;
  private final double purchasePrice;
  private final int maxPassengers;

  public AbstractVehicle(String make, int year, double purchasePrice, int maxPassengers) {
    this.make = make;
    this.productionYear = year;
    this.purchasePrice = purchasePrice;
    this.maxPassengers = maxPassengers;
  }

  @Override
  public String getMake() {
    return make;
  }

  @Override
  public int getProductionYear() {
    return productionYear;
  }

  @Override
  public double getPurchasePrice() {
    return purchasePrice;
  }

  @Override
  public int getMaxPassengers() {
    return maxPassengers;
  };
}
