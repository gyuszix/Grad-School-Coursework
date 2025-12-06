package inventory;

import java.util.Objects;

public class BasicItem implements IGeneralItem {

  private final String name;
  private int quantity;

  public BasicItem(String name, int quantity) throws IllegalArgumentException {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException();
    }
    if (quantity < 0) {
      throw new IllegalArgumentException("Quantity cannot be less than 0");
    }
    this.name = name;
    this.quantity = quantity;
  }

  public BasicItem(BasicItem other) {
    this.name = other.name;
    this.quantity = other.quantity;
  }

  public String getName() {
    return this.name;
  }

  public int getQuantity() {
    return this.quantity;
  }

  public void setQuantity(int quantity) throws IllegalArgumentException {
    if (quantity < 0) {
      throw new IllegalArgumentException("Throw exception if less than 0");
    }
    this.quantity = quantity;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof BasicItem)) { // if not a basicItem than return false
      return false;
    }
    BasicItem otherItem = (BasicItem) o; //Intellij tells me that this isn't
    // needed but I actually disagree here. This is the casting that we saw
    // in class
    return name.equalsIgnoreCase(otherItem.name); // Compare based on name
    // (case-insensitive)
  }

  @Override
  public int hashCode() {
    return Objects.hash(name.toLowerCase().hashCode());
  }

  @Override
  public String toString() {
    return "%s:%s".formatted(this.name, this.quantity); //I prefer this way,
    // but I have noticed before that it doesn't work with tests
    //return this.name + ":" + this.quantity;
  }
}
