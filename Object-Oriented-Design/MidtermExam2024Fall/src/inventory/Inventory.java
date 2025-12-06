package inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Inventory implements IGeneralInventory{

  private final List<IGeneralItem> items;

  public Inventory() {
    this.items = new ArrayList<>();
  }

  @Override
  public List<IGeneralItem> getAllItems() {
    return Collections.unmodifiableList(items);
  }

  @Override
  public void addItem(IGeneralItem item) {
    if (!items.contains(item)) {
      items.add(item);
    }
  }

  @Override
  public void removeItem(IGeneralItem item) {
    items.remove(item); // no need for logical check since this method
    // already does that
    }

    @Override
  public void changeQuantity(IGeneralItem item, int newQuantity) {
    if (newQuantity < 0 ) {
      return;
    }
    //I was considering using a rather functional oriented version but since
      // it wasn't specified I think this is easier than using streams and
      // whatnot
    for (IGeneralItem e : items) {
      if (e.equals(item)) {
        e.setQuantity(newQuantity);
        return;
      }
    }
  }
}
