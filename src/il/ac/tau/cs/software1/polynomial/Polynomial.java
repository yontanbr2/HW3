package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// only.
	private double coff[];
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coff = new double[1];
		coff[0] = 0.0;
		degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	private static int getMaxDegByArray(double[] coffs) {
		for (int i = coffs.length - 1; i >= 0; i--) {
			if (coffs[i] != 0) {
				return i;
			}
		}
		return 0;
	}

	public Polynomial(double[] coefficients) {
		degree = getMaxDegByArray(coefficients);
		coff = new double[degree + 1];
		for (int i = 0; i < degree; i++) {
			coff[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > degree) {
			return 0;
		}
		return coff[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (c == 0 && n == degree) {
			degree--;
			coff[n] = c;
			return;
		} else if (n <= degree) {
			coff[n] = c;
			return;
		}

		double[] temp = new double[n];
		for (int i = 0; i < coff.length; i++) {
			temp[i] = coff[i];
		}
		temp[n] = c;
		coff = temp;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDeg = degree > polynomial.getDegree() ? degree + 1 : polynomial.getDegree() + 1;
		double[] sum = new double[maxDeg];

		for (int i = 0; i < sum.length; i++) {
			sum[i] = coff[i] + polynomial.getCoefficient(i);
		}
		return Polynomial(sum);

	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] sum = new double[degree + 1];

		for (int i = 0; i < sum.length; i++) {
			sum[i] = coff[i] * a;
		}
		return Polynomial(sum);

	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for (int i = 0; i < coff.length; i++) {
			sum += coff[i] * Math.pow(x, i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (degree == 0) {
			return Polynomial();
		}
		double[] derivative = new double[degree];
		for (int i = 1; i < coff.length; i++) {
			derivative[i - 1] = coff[i] * i;
		}
		return Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		polynomial temp = getFirstDerivation();
		if (temp.computePolynomial(x) == 0 && temp.getFirstDerivation().computePolynomial(x) != 0) {
			return true;
		}
		return false;
	}
}
