package ru.ablaeva.arithmetic;

public class Fraction implements InnerFraction{
    private int numerator;
    private int denominator;

    public Fraction(int n, int d) {
        setNumerator(n);
        setDenominator(d);;
    }

    public int getNumerator() { 
        return numerator; 
    }

    public int getDenomirator() {
        return denominator; 
    }

    @Override
    public void setNumerator(int n) {
        this.numerator = n;
    }

    @Override
    public void setDenominator(int d) {
        if (d <= 0) {
            throw new IllegalArgumentException("Знаменатель должен быть положительным числом. Получено: " + d);
        }
        this.denominator = d;
    }

    @Override
    public double getValue() {
        return (double) numerator / denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        
        if (obj == null) {
            return false;
        }
        
        if (getClass() != obj.getClass()) {
            return false;
        }
        
        Fraction other = (Fraction) obj;
        
        return this.numerator == other.numerator && 
               this.denominator == other.denominator;
    }
    
    @Override
    public int hashCode() {
        return 31 * numerator + denominator;
    }
}
