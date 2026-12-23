package Class02;

public class ComplexNumber {
    private double real;
    private double imaginary;

    // Constructor
    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Getters (immutable so no Setters)
    public double getReal() { return real; }
    public double getImaginary() { return imaginary; }

    // Add two complex numbers
    public ComplexNumber add(ComplexNumber other) {
        double newReal = this.real + other.real;
        double newImaginary = this.imaginary + other.imaginary;
        return new ComplexNumber(newReal, newImaginary);
    }

    // Subtract two complex numbers
    public ComplexNumber subtract(ComplexNumber other) {
        double newReal = this.real - other.real;
        double newImaginary = this.imaginary - other.imaginary;
        return new ComplexNumber(newReal, newImaginary);
    }

    // Multiply two complex numbers
    public ComplexNumber multiply(ComplexNumber other) {
        double newReal = (this.real * other.real) -
                (this.imaginary * other.imaginary); // ac - bd
        double newImaginary = (this.real * other.imaginary) +
                (this.imaginary * other.real); //ad + bc
        return new ComplexNumber(newReal, newImaginary);
    }

    // Divide two complex numbers
    // (a+bi)/(c+di) = (ac+bd)/(c^2+d^2) + ((bc-ad)/(c^2+d^2))i
    public ComplexNumber divide(ComplexNumber other) {
        double denominator = Math.pow(other.real, 2) + Math.pow(other.imaginary, 2);
        double newReal = ((this.real * other.real) + (this.imaginary * other.imaginary)) / denominator;
        double newImaginary = ((this.imaginary * other.real) - (this.real * other.imaginary)) / denominator;
        return new ComplexNumber(newReal, newImaginary);
    }

    // Get the conjugate of the complex number
    public ComplexNumber conjugate() {
        return new ComplexNumber(this.real, -this.imaginary);
    }

    // Get the absolute value (magnitude) of the complex number
    public double abs() {
        return Math.sqrt(Math.pow(this.real, 2) + Math.pow(this.imaginary, 2));
    }

    // Override toString() method for better string representation
    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        } else {
            return real + " - " + Math.abs(imaginary) + "i";
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ComplexNumber) {
            ComplexNumber other = (ComplexNumber) obj;
            return this.real == other.real &&
                    this.imaginary == other.imaginary;
        }
        return false;
    }
}