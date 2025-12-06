package generics;

import taxes.ITaxableEntity;

import java.util.Comparator;

/**
 * I am having loads of trouble understanding the syntax of comparators, but
 * I believe this is the way I should extend ITaxableEntity and implement the
 * Comparator interface
 * @param <T> is a generic
 */
public class TaxableEntityTaxIDComparator <T extends ITaxableEntity> implements Comparator<T>{

  @Override
  public int compare(T taxEntity1, T taxEntity2) {
    return taxEntity1.getTaxID().compareTo(taxEntity2.getTaxID());
  }
}
