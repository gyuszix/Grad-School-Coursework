package registration;

public class BlueJurisdiction implements IJurisdiction {

  private static final double BASE_TAX = 0.03;
  private static final int EXTRA_LEVY = 99;
  private static final int LEVY_THRESHOLD_YEAR = 2000;

  @Override
  public double exciseTax(IVehicle vehicle) {
    double tax = BASE_TAX * vehicle.getPurchasePrice();
    if (vehicle.getProductionYear() < LEVY_THRESHOLD_YEAR) {
      tax += EXTRA_LEVY;
    }
    return tax;
  }
}
