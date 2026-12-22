package testfinal2;

import java.util.Stack;

public class Polynomial {
    private LinkedList terms = new LinkedList();

    public void addTerm(int coeff, int exp) {
        if (coeff == 0) {
            return;
        }
        int n = this.terms.size();
        for (int i = 0; i < n; ++i) {
            Term t = this.terms.get(i);
            if (t.exp == exp) {
                int newCoeff = t.coeff + coeff;
                if (newCoeff == 0) {
                    this.terms.removeByIndex(i);
                } else {
                    t.coeff = newCoeff;
                }
                return;
            }
            if (t.exp >= exp) continue;
            this.terms.addByIndex(new Term(coeff, exp), i);
            return;
        }
        this.terms.addLast(new Term(coeff, exp));
    }

    public static Polynomial parse(String input) {
        Polynomial poly = new Polynomial();
        String token = "";
        for (int i = 0; i < input.length(); ++i) {
            char ch = input.charAt(i);
            if (ch == ' ') continue;
            if ((ch == '+' || ch == '-') && token.length() > 0) {
                Polynomial.addToken(poly, token);
                token = "";
            }
            token = token + ch;
        }
        if (!token.isEmpty()) {
            Polynomial.addToken(poly, token);
        }
        return poly;
    }

    private static void addToken(Polynomial poly, String tok) {
        if (tok.isEmpty()) {
            return;
        }
        int sign = 1;
        if (tok.charAt(0) == '+') {
            tok = tok.substring(1);
        } else if (tok.charAt(0) == '-') {
            sign = -1;
            tok = tok.substring(1);
        }
        try {
            int exp;
            int coeff;
            int xIndex = tok.indexOf('X');
            if (xIndex >= 0) {
                String cPart = tok.substring(0, xIndex);
                int n = coeff = cPart.isEmpty() ? 1 : Integer.parseInt(cPart);
                exp = xIndex + 1 < tok.length() && tok.charAt(xIndex + 1) == '^' ? Integer.parseInt(tok.substring(xIndex + 2)) : 1;
            } else {
                coeff = Integer.parseInt(tok);
                exp = 0;
            }
            poly.addTerm(sign * coeff, exp);
        }
        catch (NumberFormatException e) {
        }
    }

    public String toString() {
        if (this.terms.size() == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.terms.size(); ++i) {
            Term t = this.terms.get(i);
            int c = t.coeff;
            int e = t.exp;
            if (i > 0) {
                sb.append(c >= 0 ? " + " : " - ");
            } else if (c < 0) {
                sb.append("-");
            }
            int ac = Math.abs(c);
            if (ac != 1 || e == 0) {
                sb.append(ac);
            }
            if (e == 0) continue;
            sb.append("X");
            if (e == 1) continue;
            sb.append("^").append(e);
        }
        return sb.toString();
    }

    public static Polynomial add(Polynomial p1, Polynomial p2) {
        Term t;
        int i;
        Polynomial res = new Polynomial();
        for (i = 0; i < p1.terms.size(); ++i) {
            t = p1.terms.get(i);
            res.addTerm(t.coeff, t.exp);
        }
        for (i = 0; i < p2.terms.size(); ++i) {
            t = p2.terms.get(i);
            res.addTerm(t.coeff, t.exp);
        }
        return res;
    }

    public static Polynomial subtract(Polynomial p1, Polynomial p2) {
        Term t;
        int i;
        Polynomial res = new Polynomial();
        for (i = 0; i < p1.terms.size(); ++i) {
            t = p1.terms.get(i);
            res.addTerm(t.coeff, t.exp);
        }
        for (i = 0; i < p2.terms.size(); ++i) {
            t = p2.terms.get(i);
            res.addTerm(-t.coeff, t.exp);
        }
        return res;
    }

    public static Polynomial multiply(Polynomial p1, Polynomial p2) {
        Polynomial res = new Polynomial();
        for (int i = 0; i < p1.terms.size(); ++i) {
            Term t1 = p1.terms.get(i);
            for (int j = 0; j < p2.terms.size(); ++j) {
                Term t2 = p2.terms.get(j);
                res.addTerm(t1.coeff * t2.coeff, t1.exp + t2.exp);
            }
        }
        return res;
    }

    public static Polynomial[] divide(Polynomial dividend, Polynomial divisor) {
        Polynomial quot = new Polynomial();
        Polynomial rem = new Polynomial();
        for (int i = 0; i < dividend.terms.size(); ++i) {
            rem.addTerm(dividend.terms.get(i).coeff, dividend.terms.get(i).exp);
        }
        if (divisor.terms.size() == 0) {
            throw new IllegalArgumentException("Cannot be divided by a polynomial of zero.");
        }
        Term ltDiv = divisor.terms.get(0);
        while (rem.terms.size() > 0 && rem.terms.get(0).exp >= ltDiv.exp) {
            Term ltRem = rem.terms.get(0);
            int c = ltRem.coeff / ltDiv.coeff;
            if (c == 0) break;
            int e = ltRem.exp - ltDiv.exp;
            quot.addTerm(c, e);
            Polynomial temp = new Polynomial();
            temp.addTerm(c, e);
            rem = Polynomial.subtract(rem, Polynomial.multiply(divisor, temp));
        }
        return new Polynomial[]{quot, rem};
    }

    public double evaluate(double x) {
        double sum = 0.0;
        for (int i = 0; i < this.terms.size(); ++i) {
            Term t = this.terms.get(i);
            sum += (double)t.coeff * Math.pow(x, t.exp);
        }
        return sum;
    }

    public static double[] findRoots(Polynomial poly) {
        if (poly.terms.size() == 0) {
            return new double[0];
        }
        int degree = poly.terms.get(0).exp;
        double[] coeffs = new double[degree + 1];
        for (int i = 0; i < poly.terms.size(); ++i) {
            Term t = poly.terms.get(i);
            coeffs[degree - t.exp] = t.coeff;
        }
        if (degree == 1) {
            return new double[]{-coeffs[1] / coeffs[0]};
        }
        if (degree == 2) {
            double b = coeffs[1];
            double a = coeffs[0];
            double c = coeffs[2];
            double d = b * b - 4.0 * a * c;
            if (d < 0.0) {
                return new double[0];
            }
            double sqrtD = Math.sqrt(d);
            return new double[]{(-b + sqrtD) / (2.0 * a), (-b - sqrtD) / (2.0 * a)};
        }
        return new double[0];
    }

    public static String infixToPostfix(String infix) {
        StringBuilder out = new StringBuilder();
        Stack<Character> ops = new Stack<Character>();
        for (char c : infix.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
                continue;
            }
            if (c == '(') {
                ops.push(Character.valueOf(c));
                continue;
            }
            if (c == ')') {
                while (!ops.isEmpty() && ((Character)ops.peek()).charValue() != '(') {
                    out.append(ops.pop());
                }
                ops.pop();
                continue;
            }
            while (!ops.isEmpty() && Polynomial.precedence(((Character)ops.peek()).charValue()) >= Polynomial.precedence(c)) {
                out.append(ops.pop());
            }
            ops.push(Character.valueOf(c));
        }
        while (!ops.isEmpty()) {
            out.append(ops.pop());
        }
        return out.toString();
    }

    public static String infixToPrefix(String infix) {
        String rev = new StringBuilder(infix).reverse().toString().replace('(', '#').replace(')', '(').replace('#', ')');
        String post = Polynomial.infixToPostfix(rev);
        return new StringBuilder(post).reverse().toString();
    }

    private static int precedence(char op) {
        switch (op) {
            case '^': {
                return 3;
            }
            case '*': 
            case '/': {
                return 2;
            }
            case '+': 
            case '-': {
                return 1;
            }
        }
        return 0;
    }
}
