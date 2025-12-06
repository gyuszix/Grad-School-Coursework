package generics;

import taxes.ITaxableEntity;

import java.util.Comparator;

/**
 * Once again it took me some time for me to realize what the correct syntax
 * is, but I think this is the right way
 * @param <T> generic
 */
public class TaxableEntityTaxLiabilityComparator <T extends ITaxableEntity> implements Comparator<T>{

  @Override
  public int compare(T taxEntity1,T taxEntity2) {
    return Double.compare(taxEntity1.getCurrentTaxLiability(),
        taxEntity2.getCurrentTaxLiability());
  }
}