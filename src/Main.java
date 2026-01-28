void main(String[] args) {
    Polynomial polynomial = new Polynomial();

    /*
    Test cases:

    polynomial.addTerm(3, 4);
    polynomial.addTerm(2, 2);
    polynomial.addTerm(3, 1);
    polynomial.addTerm(7, 0);

    polynomial.addTerm(2, 3);
    polynomial.addTerm(4, 1);
    polynomial.addTerm(5, 0);

    polynomial.addTerm(3, 4);
    polynomial.addTerm(2, 3);
    polynomial.addTerm(2, 2);
    polynomial.addTerm(7, 1);
    polynomial.addTerm(12, 0);
    */

    polynomial.addTerm(1, 3);
    polynomial.addTerm(4, 4);
    polynomial.addTerm(4, 1);
    polynomial.addTerm(0, 3);
    polynomial.addTerm(2, 2);
    polynomial.addTerm(5, 0);
    polynomial.addTerm(8, 1);
    polynomial.addTerm(3, 0);

    System.out.println("F(x) = " + polynomial);

    try {
        polynomial.store("poly.txt");
        System.out.println("Stored to poly.txt");
    }
    catch (IOException e) {
        System.out.println("Could not store to poly.txt");
    }

    Polynomial loaded_polynomial = new Polynomial();

    try {
        loaded_polynomial.load("poly.txt");
        System.out.println("Loaded:");
        System.out.println("Q(x) = " + loaded_polynomial);
    }
    catch (IOException e) {
        System.out.println("Could not load ");
    }
}