import org.junit.jupiter.api.Test;
import registration.Automobile;

import static org.junit.jupiter.api.Assertions.*;

public class AutomobileTest {

  @Test
  public void testAutomobileAttributes() {
    Automobile car = new Automobile("Toyota", 2020, 20000);

    assertEquals("Toyota", car.getMake());
    assertEquals(2020, car.getProductionYear());
    assertEquals(20000, car.getPurchasePrice(), 0.01);
    assertEquals(5, car.getMaxPassengers());
  }

  @Test
  public void testToString() {
    Automobile car = new Automobile("Toyota", 2020, 20000);
    String expectedString = "AUTO: Toyota Year(2020) Price = $20000.00";
    assertEquals(expectedString, car.toString());
  }
}
