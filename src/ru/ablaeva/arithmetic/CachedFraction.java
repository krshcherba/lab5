package ru.ablaeva.arithmetic;

public class CachedFraction implements InnerFraction {
    private Fraction fraction;
    private Double cachedValue;
    private boolean isCacheValid;
    
    public CachedFraction(int numerator, int denominator) {
        this.fraction = new Fraction(numerator, denominator);
        this.isCacheValid = false;
        this.cachedValue = null;
    }
    
    public CachedFraction(Fraction fraction) {
        this.fraction = fraction;
        this.isCacheValid = false;
        this.cachedValue = null;
    }
    
    public CachedFraction() {
        this(0, 1);
    }
    
    @Override
    public double getValue() {
        if (!isCacheValid) {
            cachedValue = fraction.getValue();
            isCacheValid = true;
        }
        return cachedValue;
    }
    
    @Override
    public void setNumerator(int n) {
        fraction.setNumerator(n);
        invalidateCache();
    }
    
    @Override
    public void setDenominator(int d) {
        fraction.setDenominator(d);
        invalidateCache();
    }
    
    private void invalidateCache() {
        isCacheValid = false;
        cachedValue = null;
    }
    
    public int getNumerator() {
        return fraction.getNumerator();
    }
    
    public int getDenominator() {
        return fraction.getDenominator();
    }
    
    public void invalidate() {
        invalidateCache();
    }
    
    public boolean isCacheValid() {
        return isCacheValid;
    }
    
    @Override
    public String toString() {
        return fraction.toString();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        CachedFraction other = (CachedFraction) obj;
        return fraction.equals(other.fraction);
    }
    
    @Override
    public int hashCode() {
        return fraction.hashCode();
    }
}