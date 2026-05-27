package org.junit.internal;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

public class TextListener extends RunListener {

    private final PrintStream writer;

    public TextListener(JUnitSystem system) {
        this(system.out());
    }

    public TextListener(PrintStream writer) {
        this.writer = writer;
    }

    @Override
    public void testRunFinished(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testStarted(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testFailure(Failure failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testIgnored(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
      * Internal methods
      */
    private PrintStream getWriter() {
        return writer;
    }

    protected void printHeader(long runTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printFailures(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printFailure(Failure each, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printFooter(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the formatted string of the elapsed time. Duplicated from
     * BaseTestRunner. Fix it.
     */
    protected String elapsedTimeAsString(long runTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
