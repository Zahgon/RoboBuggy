package org.junit.experimental.results;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.internal.TextListener;
import org.junit.runner.JUnitCore;
import org.junit.runner.Request;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

/**
 * A test result that prints nicely in error messages.
 * This is only intended to be used in JUnit self-tests.
 * For example:
 *
 * <pre>
 *    assertThat(testResult(HasExpectedException.class), isSuccessful());
 * </pre>
 */
public class PrintableResult {

    private Result result;

    /**
     * The result of running JUnit on {@code type}
     */
    public static PrintableResult testResult(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The result of running JUnit on Request {@code request}
     */
    public static PrintableResult testResult(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A result that includes the given {@code failures}
     */
    public PrintableResult(List<Failure> failures) {
        this(new FailureList(failures).result());
    }

    private PrintableResult(Result result) {
        this.result = result;
    }

    /**
     * Returns the number of failures in this result.
     */
    public int failureCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
