import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.FileWriter;


public class Polynomial {
    private ArrayList<Term> terms;

    public Polynomial() {
        terms = new ArrayList<>();
    }

    public void addTerm(int coefficient, int exponent) {
        // Terms with a coefficient of 0 are equal to 0, so don't add a term
        if (coefficient == 0) {
            return;
        }

        // Create a new term, then sort it into terms
        Term unsortedTerm = new Term(coefficient, exponent);

        // Add the term if it is the first term
        if (terms.isEmpty()) {
            terms.add(unsortedTerm);
            return;
        }

        // Sort the term, if a term with an equal exponent is found, add their coefficients
        for (int i = 0; i <= terms.size(); i++) {
            // Smallest term
            if (i == terms.size()) {
                terms.add(unsortedTerm);
                break;
            }

            // Skip to next term if exponent is smaller
            if (unsortedTerm.compareTo(terms.get(i)) < 0) {
                continue;
            }

            // Add coefficients of same exponent terms
            if (unsortedTerm.equals(terms.get(i))) {
                terms.get(i).setCoefficient(terms.get(i).getCoefficient() + unsortedTerm.getCoefficient());
                break;
            }

            // Insert term
            terms.add(i, unsortedTerm);
            break;
        }
    }

    @Override
    public String toString() {
        String polynomailString = "";

        for (int i = 0; i < terms.size(); i++) {
            polynomailString += terms.get(i);
            if (i < terms.size() - 1) {
                polynomailString += " + ";
            }
        }

        return polynomailString;
    }

    public void store(String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Term term : terms) {
                writer.write(term.getCoefficient() + " " + term.getExponent() + "\n");
            }
        }
    }

    public void load(String filename) throws IOException {
        try (FileReader reader = new FileReader(filename)) {
            int character;
            String line = "";
            int coefficient;
            int exponent;
            while ((character = reader.read()) != -1) {
                if ((char) character != '\n') {
                    line += (char) character;
                }
                else {
                    coefficient = Integer.parseInt(line.substring(0, line.indexOf(" ")));
                    exponent = Integer.parseInt(line.substring(line.indexOf(" ") + 1));

                    addTerm(coefficient, exponent);

                    line = "";
                }
            }
        }
    }
}
