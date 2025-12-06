import org.junit.jupiter.api.Test;
import registration.BlueJurisdiction;
import registration.Automobile;
import registration.IVehicle;

import static org.junit.jupiter.api.Assertions.*;

public class BlueJurisdictionTest {

  @Test
  public void testExciseTaxRecentVehicle() {
    BlueJurisdiction blueJurisdiction = new BlueJurisdiction();
    IVehicle car = new Automobile("Toyota", 2020, 20000);

    // Expecting 3% of 20000, no additional fee
    double expectedTax = 20000 * 0.03;
    assertEquals(expectedTax, blueJurisdiction.exciseTax(car), 0.01);
  }

  @Test
  public void testExciseTaxOldVehicle() {
    BlueJurisdiction blueJurisdiction = new BlueJurisdiction();
    IVehicle oldCar = new Automobile("Ford", 1999, 15000);

    // Expecting 3% of 15000 + $99 additional fee
    double expectedTax = 15000 * 0.03 + 99;
    assertEquals(expectedTax, blueJurisdiction.exciseTax(oldCar), 0.01);
  }
}
