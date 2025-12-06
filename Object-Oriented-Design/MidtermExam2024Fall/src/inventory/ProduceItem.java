package inventory;

import java.util.Objects;

public class ProduceItem extends BasicItem implements IGeneralItem {

  private final String expirationDate;

  public ProduceItem(String name, int quantity, String expirationDate)
      throws IllegalArgumentException {
    super(name, quantity);
    if (expirationDate == null || expirationDate.isBlank()) {
      throw new IllegalArgumentException("expirationDate cannot be null or an"
          + " empty string"); //the null check has to be first otherwise the
      // tests will throw an error. Another one of those that took me a while
      // to figure out.
    }
    this.expirationDate = expirationDate;
  }

  public ProduceItem(ProduceItem other) {
    super(other);
    this.expirationDate = other.expirationDate;
  }

  public String getExpirationDate() {
    return this.expirationDate;
  }

  /**
   * This was rather difficult to figure out, not convinced this is the best
   * way, but it seems to be working like this
   * @param o object
   * @return bool comparing any two objects
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof BasicItem)) {
      return false;
    }

    BasicItem otherItem = (BasicItem) o;

    //If is an instance of ProduceItem than compare both the names and exp date
    if (otherItem instanceof ProduceItem) {

      ProduceItem otherProduceItem = (ProduceItem) otherItem;

      return super.equals(otherProduceItem)
          && expirationDate.equals(otherProduceItem.expirationDate);
    }
    //otherwise compare just the names, defined in basicItem
    return super.equals(otherItem);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), expirationDate);
  }

  @Override
  public String toString() {
    return "%s:%s".formatted(super.toString(), this.expirationDate);
    //return super.toString() + ":" + this.expirationDate;  I prefer to use this
  }
}
