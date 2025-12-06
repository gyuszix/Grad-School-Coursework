package registration;

import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class Registration implements IRegistration{

  private IVehicle vehicle;
  private IJurisdiction jurisdiction;
  private List<Person> owners;
  private int registrationYear;

  public Registration(IVehicle vehicle, IJurisdiction jurisdiction,
                      List<Person> owners, int registrationYear) {
    if (vehicle == null || jurisdiction == null || owners == null || owners.isEmpty()) {
      throw new IllegalArgumentException("Invalid registration details.");
    }
    this.vehicle = vehicle;
    this.jurisdiction = jurisdiction;
    this.owners = Collections.unmodifiableList(owners); // Ensure immutability
    this.registrationYear = registrationYear;
  }

  @Override
  public int getRegistrationYear() {
    return registrationYear;
  }

  @Override
  public int getProductionYear() {
    return vehicle.getProductionYear();
  }

  @Override
  public IJurisdiction getJurisdiction() {
    return jurisdiction;
  }

  @Override
  public List<Person> getOwners() {
    return owners; // this might needs to be done on method level instead of
    // class level
  }

  @Override
  public int getMaxPassengers() {
    return vehicle.getMaxPassengers();
  }

  @Override
  public double calculateExciseTax() {
    return jurisdiction.exciseTax(vehicle);
  }

  @Override
  public String toString() {
    StringBuilder ownerList = new StringBuilder();
    for (int i = 0; i < owners.size(); i++) {
      ownerList.append(owners.get(i).toString());
      if (i < owners.size() - 1) {
        ownerList.append("; ");
      }
    }

    return "Registration:\n" + vehicle.toString() +
        "\nOwned By: " + ownerList +
        "\nYear: " + registrationYear +
        "\nExcise Tax: $" + String.format("%.2f", calculateExciseTax());
  }



  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Registration other = (Registration) obj;
    return registrationYear == other.registrationYear &&
        vehicle.equals(other.vehicle) &&
        owners.equals(other.owners);
  }

  @Override
  public int hashCode() {
    return Objects.hash(vehicle, registrationYear, owners);
  }



}
