package testfinal2;

public class Term {
    public int coeff;
    public int exp;

    public Term(int coeff, int exp) {
        this.coeff = coeff;
        this.exp = exp;
    }

    public String toString() {
        if (this.exp == 0) {
            return String.valueOf(this.coeff);
        }
        if (this.coeff == 1) {
            if (this.exp == 1) {
                return "X";
            }
            return "X^" + this.exp;
        }
        if (this.coeff == -1) {
            if (this.exp == 1) {
                return "-X";
            }
            return "-X^" + this.exp;
        }
        if (this.exp == 1) {
            return this.coeff + "X";
        }
        return this.coeff + "X^" + this.exp;
    }
}
