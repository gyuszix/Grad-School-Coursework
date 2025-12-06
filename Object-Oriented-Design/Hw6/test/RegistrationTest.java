import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import registration.*;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationTest {

  private IVehicle car;
  private IJurisdiction blueJurisdiction;
  private List<Person> owners;
  private Registration registration;

  @BeforeEach
  public void setUp() {
    car = new Automobile("Toyota", 2020, 20000);
    blueJurisdiction = new BlueJurisdiction();
    owners = Collections.singletonList(new Person("John Doe", "123 Main St"));
    registration = new Registration(car, blueJurisdiction, owners, 2022);
  }

  @Test
  public void testRegistrationAttributes() {
    assertEquals(2022, registration.getRegistrationYear());
    assertEquals(2020, registration.getProductionYear());
    assertEquals(blueJurisdiction, registration.getJurisdiction());
    assertEquals(owners, registration.getOwners());
    assertEquals(5, registration.getMaxPassengers());
  }

  @Test
  public void testCalculateExciseTax() {
    double expectedTax = blueJurisdiction.exciseTax(car);
    assertEquals(expectedTax, registration.calculateExciseTax(), 0.01);
  }

  @Test
  public void testEqualsAndHashCode() {
    Registration duplicateRegistration = new Registration(car, blueJurisdiction, owners, 2022);
    assertEquals(registration, duplicateRegistration);
    assertEquals(registration.hashCode(), duplicateRegistration.hashCode());

    IVehicle differentCar = new Automobile("Honda", 2021, 18000);
    Registration differentRegistration = new Registration(differentCar, blueJurisdiction, owners, 2022);
    assertNotEquals(registration, differentRegistration);
  }
}
