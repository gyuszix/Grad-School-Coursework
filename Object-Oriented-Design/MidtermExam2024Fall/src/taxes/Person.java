package taxes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Person implements ITaxableEntity {

  private final String name;
  private final String taxID;
  private final int dependents;
  private final List<Address> addresses;

  public Person(String name, String taxID, Address address, int dependents)
      throws IllegalArgumentException {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Not a valid name");
    }
    if (taxID == null || taxID.length() != 9) {
      throw new IllegalArgumentException("Not a valid taxID");
    }
    if (dependents < 0 || dependents > 10) {
      throw new IllegalArgumentException("Not a valid number for dependents");
    }
    this.name = name;
    this.taxID = taxID;
    this.dependents = dependents;
    this.addresses = new ArrayList<>();
    this.addresses.add(address);
  }

  public Person(Person other) {
    this.name = other.name;
    this.taxID = other.taxID;
    this.dependents = other.dependents;
    this.addresses = new ArrayList<>();
    for (Address address : other.addresses) {
      this.addresses.add(new Address(address));
    }
  }

  @Override
  public List<Address> getAddresses() {
    return new ArrayList<>(addresses);
  }

  @Override
  public void addAddress(Address anAddress) {
    //only add if they aren't in
    if (!addresses.contains(anAddress)) {
      addresses.add(anAddress);
    }
  }

  public String getName() {
    return name;
  }

  @Override
  public String getTaxID() {
    return this.taxID;
  }

  @Override
  public double getCurrentTaxLiability() {
    double whatIsOwed = 0.0;

    for (Address e : addresses) {
      whatIsOwed += e.getTaxes().getTaxLiability();
    }
    return whatIsOwed / Math.max(1, dependents);
  }

  @Override
  public void updateAddress(Address oldAddress, Address newAddress) {
    if (addresses.contains(oldAddress) && !addresses.contains(newAddress)) {
      addresses.remove(oldAddress);
      addresses.add(newAddress);
    }
  }

  //This actually literally took me hours, I tried many iterations but I
  // would keep running into a brick wall, by the end I was grateful that it
  // passed the tests
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null) {
      return false;
    }
    if (o instanceof Person) {
      Person other = (Person) o;
      return name.equalsIgnoreCase(other.name)
          && taxID.equalsIgnoreCase(other.taxID);
    }
    if (o instanceof Company) {
      Company other = (Company) o;
      return name.equalsIgnoreCase(other.getName())
          && taxID.equalsIgnoreCase(other.getTaxID());
    }
    return false;
  }

  @Override
  public int hashCode() {
    return Objects.hash(name.toLowerCase(), taxID.toLowerCase());
  }

  @Override
  public String toString() {
    return "Name: %s taxID: %s number of dependents: %s".formatted(name,
        taxID, dependents);
  }
}
