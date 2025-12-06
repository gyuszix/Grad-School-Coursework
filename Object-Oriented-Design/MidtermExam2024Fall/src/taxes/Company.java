package taxes;

import java.util.*;

public class Company implements ICorporateTaxableEntity {

  private final String name;
  private final String taxID;
  private final List<Address> addresses;
  private final List<Person> employees;

  public Company(String name, String taxID, Address address)
      throws IllegalArgumentException {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Invalid name");
    }
    if (taxID == null || taxID.length() != 9) {
      throw new IllegalArgumentException("Invalid taxID");
    }
    this.name = name;
    this.taxID = taxID;
    this.addresses = new ArrayList<>();
    this.employees = new ArrayList<>();
    addAddress(address);
  }

  public Company(Company other) {
    this.name = other.name;
    this.taxID = other.taxID;
    this.addresses = new ArrayList<>();
    for (Address address : other.addresses) {
      this.addresses.add(new Address(address));
    }
    this.employees = new ArrayList<>();
    for (Person employee : other.employees) {
      this.employees.add(new Person(employee));
    }
  }

  public String getName() {
    return this.name;
  }

  @Override
  public String getTaxID() {
    return this.taxID;
  }

  @Override
  public List<Address> getAddresses() {
    return Collections.unmodifiableList(addresses);
  }

  @Override
  public void addAddress(Address anAddress) {
    if (!addresses.contains(anAddress)) {
      addresses.add(anAddress);
    }
  }

  @Override
  public void updateAddress(Address oldAddress, Address newAddress) {
    if (addresses.contains(oldAddress) && !addresses.contains(newAddress)) {
      addresses.remove(oldAddress);
      addresses.add(newAddress);
    }
  }

  @Override
  public double getCurrentTaxLiability() {
    double whatIsOwed = 0.0;

    for (Address address : addresses) {
      whatIsOwed += address.getTaxes().getTaxLiability();
    }
    return whatIsOwed;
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
    if (o instanceof Company) {
      Company other = (Company) o;

      return name.equalsIgnoreCase(other.getName())
          && taxID.equalsIgnoreCase(other.getTaxID());
    }
    if (o instanceof Person) {
      Person other = (Person) o;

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
    return "Name: %s taxID: %s".formatted(name,
        taxID);
  }

  @Override
  public List<Person> getEmployees() {
    return Collections.unmodifiableList(employees);
  }

  @Override
  public void addEmployee(Person p) {
    //only add if they are not in
    if (!employees.contains(p)) {
      employees.add(p);
    }
  }
}
