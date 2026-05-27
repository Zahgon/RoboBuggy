package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * A {@code TestFailure} collects a failed test together with
 * the caught exception.
 *
 * @see TestResult
 */
public class TestFailure {

    protected Test fFailedTest;

    protected Throwable fThrownException;

    /**
     * Constructs a TestFailure with the given test and exception.
     */
    public TestFailure(Test failedTest, Throwable thrownException) {
        fFailedTest = failedTest;
        fThrownException = thrownException;
    }

    /**
     * Gets the failed test.
     */
    public Test failedTest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the thrown exception.
     */
    public Throwable thrownException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a short description of the failure.
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a String containing the stack trace of the error
     * thrown by TestFailure.
     */
    public String trace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a String containing the message from the thrown exception.
     */
    public String exceptionMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the error is considered a failure
     * (i.e. if it is an instance of {@code AssertionFailedError}),
     * {@code false} otherwise.
     */
    public boolean isFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
