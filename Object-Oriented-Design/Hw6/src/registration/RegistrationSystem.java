package registration;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

public class RegistrationSystem {

  private static RegistrationSystem instance;
  private List<IRegistration> registrations;

  private RegistrationSystem() {
    registrations = new ArrayList<>();
    // private constructor
  }
  public static RegistrationSystem getInstance() {
    if (instance == null) {
      instance = new RegistrationSystem();
    }
    return instance;
  }

  public IVehicle createVehicle(String kind, String make, int year, double purchasePrice) throws IllegalArgumentException {
    if (kind == null || kind.isEmpty() ||make == null || make.isEmpty() || year < 1900 || year > 2023 || purchasePrice < 0) {
      throw new IllegalArgumentException("Invalid parameters for vehicle creation.");
    }
    kind = kind.trim().toLowerCase();

    switch (kind) {
      case "boat":
        return new Boat(make, year, purchasePrice);
      case "auto":
        return new Automobile(make, year, purchasePrice);
      case "motorcycle":
        return new Motorcycle(make, year, purchasePrice);
      default:
        return null;
    }
  }


  public void register(IVehicle vehicle, IJurisdiction jurisdiction, int registrationYear, List<Person> owners) {
    IRegistration registration = new Registration(vehicle, jurisdiction, owners, registrationYear);
    if (!registrations.contains(registration)) {
      registrations.add(registration);
    }
  }

  public List<IRegistration> getAllRegistrations() {
    return Collections.unmodifiableList(registrations);
  }

  public List<IRegistration> getFilteredList(Predicate<IRegistration> query) {
    List<IRegistration> filteredList = new ArrayList<>();
    for (IRegistration reg : registrations) {
      if (query.test(reg)) {
        filteredList.add(reg);
      }
    }
    return Collections.unmodifiableList(filteredList);
  }

  public void reboot() {
    registrations.clear();
  }
}

