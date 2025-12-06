package registration;

public class GreenJurisdiction implements IJurisdiction{

  private static final double BASE_TAX = 0.04;
  private static final int EXTRA_LEVY = 100;

  @Override
  public double exciseTax(IVehicle vehicle) {
    return BASE_TAX * vehicle.getPurchasePrice()
        + EXTRA_LEVY * vehicle.getMaxPassengers();

  }
}
