package junit.framework;

import org.junit.runner.Describable;
import org.junit.runner.Description;

public class JUnit4TestCaseFacade implements Test, Describable {

    private final Description fDescription;

    JUnit4TestCaseFacade(Description description) {
        fDescription = description;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int countTestCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run(TestResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Description getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
