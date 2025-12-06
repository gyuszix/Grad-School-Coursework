import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import taxes.Person;
import taxes.Company;
import taxes.TaxLien;
import taxes.Address;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * If you are wondering why my tests seem like they are repeating some of the
 * tests in ITaxableEntityTest is because I completed this test class before
 * I realized that there was a test class already given. In any case, this is
 * unrelated
 * I like to see my tests on the same line, hence the rather long code for
 * some of them
 */
public class ICorporateTaxableEntityTest {

  private Company company;
  private Address companyAddress;
  private Person employee;

  @BeforeEach
  void setUp() {
    TaxLien taxLien = new TaxLien("MI", 100_000.0, false);
    companyAddress = new Address("123 NEST", "Racoon City", "MI","666", taxLien);
    company = new Company("Umbrella Corporation", "112358132", companyAddress);
    employee = new Person("Leon Kennedy", "123456789", companyAddress, 1);
  }

  //I got this from the ITaxableEntityTest, I hope that is allowed
  @Test
  void testAddGetAddresses() {
    // Initially, the company's address list should contain the companyAddress
    assertEquals(companyAddress, company.getAddresses().getFirst());

    // Create a copy of the companyAddress to test for equality
    Address copyAddress = new Address("123 NEST", "Racoon City", "MI", "666", companyAddress.getTaxes());
    assertEquals(companyAddress, copyAddress);

    // Add a new address to the employee
    Address newAddress = new Address("RCPD", "Racoon City", "MI","777",
        new TaxLien("MI", 50_000.0, true));
    employee.addAddress(newAddress);

    // Verify the address list for the employee
    List<Address> expectedAddresses = new ArrayList<>();
    expectedAddresses.add(companyAddress);
    expectedAddresses.add(newAddress);

    // Check if both lists have the same size and contain the same elements
    assertTrue(expectedAddresses.size() == employee.getAddresses().size() && expectedAddresses.containsAll(employee.getAddresses()) && employee.getAddresses().containsAll(expectedAddresses));

    // Attempt to add the same address again (no duplicates allowed)
    employee.addAddress(newAddress);

    // The size of the address list should not change
    assertTrue(expectedAddresses.size() == employee.getAddresses().size() && expectedAddresses.containsAll(employee.getAddresses()) && employee.getAddresses().containsAll(expectedAddresses));

    // Test with a new company address for another company
    Address anotherAddress = new Address("789 Biohazard St", "Raccoon City", "MI", "999", new TaxLien("MI",100_000.0, true));
    Company anotherCompany = new Company("BioTech Corp", "987654321", anotherAddress);
    // Verify the address is correctly set for the new company
    assertEquals(anotherAddress, anotherCompany.getAddresses().get(0));
  }


  @Test
  void  testDoppelganger() {
    Person doppelgangerEmployee = new Person(employee);

    assertNotSame(employee, doppelgangerEmployee);
    assertEquals(employee.getName(), doppelgangerEmployee.getName());
    assertEquals(employee.getTaxID(), doppelgangerEmployee.getTaxID());
    assertEquals(employee.getAddresses().size(), doppelgangerEmployee.getAddresses().size());
    //I originally wanted to use index(0) but realized there is an easier way
    assertNotSame(employee.getAddresses().getFirst(), doppelgangerEmployee.getAddresses().getFirst());
  }

  @Test
  void testEvilTwinCompany() {

    company.addEmployee(employee);
    Company evilTwinCompany = new Company(company);

    assertNotSame(company, evilTwinCompany);
    assertEquals(company.getName(), evilTwinCompany.getName());
    assertEquals(company.getTaxID(), evilTwinCompany.getTaxID());
    assertEquals(company.getAddresses().size(), evilTwinCompany.getAddresses().size());
    assertEquals(company.getEmployees().size(), evilTwinCompany.getEmployees().size());
    assertNotSame(company.getEmployees().getFirst(), evilTwinCompany.getEmployees().getFirst());
  }

  @Test
  void testAddEmployeeWithValidData() {
    company.addEmployee(employee);
    List<Person> employees = company.getEmployees();

    assertTrue(employees.contains(employee));
  }

  @Test
  void testAddEmployeeButDuplicate() {
    company.addEmployee(employee);
    company.addEmployee(employee);
    List<Person> employees = company.getEmployees();

    assertEquals(1, employees.size());
  }

  @Test
  void testGetEmployeesButSafe() throws UnsupportedOperationException{
    company.addEmployee(employee);
    List<Person> employees = company.getEmployees();

    assertThrows(UnsupportedOperationException.class, () ->{employees.remove(1);});
  }

  @Test
  void testGetEmployeesButEmptyList() {
    assertTrue(company.getEmployees().isEmpty());
  }

  @Test
  void addEmployeeIllegalInput() {
    TaxLien taxLien = new TaxLien("MI", 0.0, false);
    Address address = new Address("123 NEST", "Racoon City", "MI","666", taxLien);

    assertThrows(IllegalArgumentException.class, () -> new Person("", "", address, 0));
  }

  @Test
  void testGetCurrentTaxLiability() {
    double expectedLiability = companyAddress.getTaxes().getTaxLiability();

    assertEquals(expectedLiability, company.getCurrentTaxLiability(), 0.01);
  }

  @Test
  void testEqualsButDifferentObjects() {
    Company other = new Company("Blue Umbrella Corporation", "112358132", companyAddress);
    assertNotEquals(company, other);
  }

  @Test
  void testEqualsSameNameSameTaxID() {
    Company other = new Company("Umbrella Corporation", "112358132", companyAddress);
    assertEquals(company, other);
  }

  @Test
  void testEqualsDifferentTypesSameNameSameTaxID() {
    String taxID = "123456789";
    Address personAddress = new Address("Sewers Under", "Racoon City","MI", "777", new TaxLien("MI", 50_000.0, true));
    Company company = new Company("UMBRELLA CORPORATION", taxID, companyAddress);
    Person person = new Person("umbrella corporation", taxID, personAddress, 0);

    assertTrue(company.equals(person), "same name, same tax id regardless of type ");
    assertTrue(person.equals(company), "same name, same tax id regardless of type");
  }

  @Test
  void testEqualsDifferentNamesAndTaxIDs() {
    Person personAda = new Person("Ada Wong", "123456789", companyAddress, 0);

    //should be the same regardless which object we are calling the equals
    // method from
    assertNotEquals(company,personAda);
    assertNotEquals(personAda, company);
    assertNotEquals(employee,personAda);
    assertNotEquals(personAda, employee);
  }

  @Test
  void testAddAddressesToPersons() {
    TaxLien newTaxLien = new TaxLien("MI", 140_000.0, true);
    Address newAddress = new Address("RCPD", "Racoon City", "MI", "888", newTaxLien);
    Address newAddress2 = new Address("The Mansion", "Racoon City", "MI", "888", newTaxLien);
    employee.addAddress(newAddress);
    employee.addAddress(newAddress2);

    assertTrue(employee.getAddresses().contains(newAddress));
    assertTrue(employee.getAddresses().contains(newAddress2));
  }

  @Test
  void testAddTheSamePersonMore() {
    int initialSize = employee.getAddresses().size();
    int subsequentSize = employee.getAddresses().size();
    employee.addAddress(companyAddress);

    assertEquals(initialSize, subsequentSize);
  }

  @Test
  void testPersonWithInvalidTaxID() {
    TaxLien taxLien = new TaxLien("MI", 100.0, false);
    Address address = new Address("123 NEST", "Raccoon City", "MI", "666", taxLien);

    assertThrows(IllegalArgumentException.class, () -> new Person("Valid Name", "123", address, 1));
    assertThrows(IllegalArgumentException.class, () -> new Person("name", null, address, 1));
  }

  @Test
  void testUpdateAddressIn() {
    Address newAddress = new Address("777 Orphanage", "Raccoon City", "MI", "999", new TaxLien("MI", 200_000.0, false));
    employee.updateAddress(companyAddress, newAddress);

    assertTrue(employee.getAddresses().contains(newAddress));
    assertFalse(employee.getAddresses().contains(companyAddress));
  }

  @Test
  void testUpdateAddressThatIsJustNo() {
    Address nonexistentAddress = new Address("Doesn't exist St", "Raccoon City", "MI", "000", new TaxLien("MI", 0.0, false));
    Address newAddress = new Address("456 New Address", "Raccoon City", "MI", "999", new TaxLien("MI", 200_000.0, false));
    employee.updateAddress(nonexistentAddress, newAddress);

    assertFalse(employee.getAddresses().contains(newAddress));
  }

  // I am actually quite proud of this, I used this to check my logic if it
  // works correctly for any number of dependents, And I even managed to use
  // the C++ style loop which coming from python I am not too familiar with
  @Test
  void testPersonLiabilityWithDependents() {
    double baseLiability = companyAddress.getTaxes().getTaxLiability();

    for (int numberOfDependents = 0; numberOfDependents <= 10; numberOfDependents++) {
      //this lines makes sure that if we have 0 dependents we still divide by 1
      double expectedLiability = baseLiability / Math.max(numberOfDependents, 1);
      Person dependentPerson = new Person("Leon S. Kennedy", "696969696", companyAddress, numberOfDependents);
      assertEquals(expectedLiability, dependentPerson.getCurrentTaxLiability(), 0.01, "Mistake in dependents logic for: " + numberOfDependents);
    }
  }
}