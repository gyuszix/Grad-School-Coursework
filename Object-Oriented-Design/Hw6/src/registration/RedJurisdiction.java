package registration;

public class RedJurisdiction implements IJurisdiction {

  private static final double BASE_TAX = 0.05;

  @Override
  public double exciseTax(IVehicle vehicle) {
    return vehicle.getPurchasePrice() * BASE_TAX;
  }
}
