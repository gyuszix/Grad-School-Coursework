import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import registration.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationSystemTest {

  private RegistrationSystem system;
  private IJurisdiction blueJurisdiction;
  private IJurisdiction redJurisdiction;
  private IVehicle car;
  private IVehicle motorcycle;
  private List<Person> owners;

  @BeforeEach
  public void setup() {
    system = RegistrationSystem.getInstance();
    system.reboot();  // Clear any previous registrations
    blueJurisdiction = new BlueJurisdiction();
    redJurisdiction = new RedJurisdiction();
    car = new Automobile("Toyota", 2020, 20000);
    motorcycle = new Motorcycle("Harley", 2019, 15000);
    owners = Collections.singletonList(new Person("John Doe", "123 Main St"));
  }

  @Test
  public void testSingletonInstance() {
    assertNotNull(system, "System instance should not be null.");
    assertSame(system, RegistrationSystem.getInstance(), "Only one instance should exist.");
  }

  @Test
  public void testCreateVehicle() {
    IVehicle boat = system.createVehicle("boat", "Yamaha", 2018, 30000);
    assertNotNull(boat);
    assertEquals("Yamaha", boat.getMake());
    assertEquals(2018, boat.getProductionYear());
    assertEquals(30000, boat.getPurchasePrice(), 0.01);

  }

  @Test
  public void testRegisterAndDuplicate() {
    // Register a car in blue jurisdiction
    system.register(car, blueJurisdiction, 2022, owners);

    // Try to add the same registration (should be treated as duplicate)
    system.register(car, blueJurisdiction, 2022, owners);

    List<IRegistration> allRegistrations = system.getAllRegistrations();
    assertEquals(1, allRegistrations.size(), "Duplicate registration should not be added.");

    // Register the motorcycle in a different year
    system.register(motorcycle, redJurisdiction, 2021, owners);
    assertEquals(2, system.getAllRegistrations().size(), "Both unique registrations should be present.");
  }

  @Test
  public void testFilteredRegistrationsByJurisdiction() {
    // Register a car and motorcycle in different jurisdictions
    system.register(car, blueJurisdiction, 2022, owners);
    system.register(motorcycle, blueJurisdiction, 2022, owners);
    system.register(car, redJurisdiction, 2023, owners);

    List<IRegistration> blueRegistrations = system.getFilteredList(
        reg -> reg.getJurisdiction() instanceof BlueJurisdiction
    );
    assertEquals(2, blueRegistrations.size(), "There should be 2 registrations in Blue Jurisdiction.");

    List<IRegistration> redRegistrations = system.getFilteredList(
        reg -> reg.getJurisdiction() instanceof RedJurisdiction
    );
    assertEquals(1, redRegistrations.size(), "There should be 1 registration in Red Jurisdiction.");
  }

  @Test
  public void testExciseTaxCalculation() {
    // Register a car and motorcycle in different jurisdictions
    system.register(car, blueJurisdiction, 2022, owners);
    system.register(motorcycle, redJurisdiction, 2022, owners);

    List<IRegistration> allRegistrations = system.getAllRegistrations();
    assertEquals(2, allRegistrations.size());

    // Check tax calculation for each jurisdiction
    IRegistration carRegistration = allRegistrations.get(0);
    IRegistration motorcycleRegistration = allRegistrations.get(1);

    assertEquals(600, carRegistration.calculateExciseTax(), 0.01,
        "Blue Jurisdiction tax should be 3% of 20000.");

    assertEquals(750, motorcycleRegistration.calculateExciseTax(), 0.01,
        "Red Jurisdiction tax should be 5% of 15000.");
  }

  @Test
  public void testRebootClearsRegistrations() {
    system.register(car, blueJurisdiction, 2022, owners);
    system.register(motorcycle, redJurisdiction, 2023, owners);

    assertEquals(2, system.getAllRegistrations().size(), "There should be 2 registrations initially.");

    system.reboot();
    assertEquals(0, system.getAllRegistrations().size(), "Reboot should clear all registrations.");
  }
}
