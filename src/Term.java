import java.util.Objects;

public class Term {
    private int coefficient;
    private int exponent;

    public Term(int coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }

    public void setExponent(int exponent) {
        this.exponent = exponent;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public int getExponent() {
        return exponent;
    }

    @Override
    public String toString() {
        if (exponent == 0) {
            return "" + coefficient;
        }
        return coefficient + "x^" + exponent;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Term other = (Term) object;
        return this.exponent == other.exponent;
    }

    public int compareTo(Term other) {
        return this.exponent - other.exponent;
    }
}
