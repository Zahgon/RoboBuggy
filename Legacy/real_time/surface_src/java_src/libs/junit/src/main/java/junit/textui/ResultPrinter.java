package junit.textui;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Enumeration;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.TestFailure;
import junit.framework.TestListener;
import junit.framework.TestResult;
import junit.runner.BaseTestRunner;

public class ResultPrinter implements TestListener {

    PrintStream fWriter;

    int fColumn = 0;

    public ResultPrinter(PrintStream writer) {
        fWriter = writer;
    }

    /* API for use by textui.TestRunner */
    synchronized void print(TestResult result, long runTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void printWaitPrompt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Internal methods */
    protected void printHeader(long runTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printErrors(TestResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printFailures(TestResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printDefects(Enumeration<TestFailure> booBoos, int count, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void printDefect(TestFailure booBoo, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printDefectHeader(TestFailure booBoo, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printDefectTrace(TestFailure booBoo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printFooter(TestResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the formatted string of the elapsed time.
     * Duplicated from BaseTestRunner. Fix it.
     */
    protected String elapsedTimeAsString(long runTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrintStream getWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see junit.framework.TestListener#addError(Test, Throwable)
     */
    public void addError(Test test, Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see junit.framework.TestListener#addFailure(Test, AssertionFailedError)
     */
    public void addFailure(Test test, AssertionFailedError t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see junit.framework.TestListener#endTest(Test)
     */
    public void endTest(Test test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see junit.framework.TestListener#startTest(Test)
     */
    public void startTest(Test test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
