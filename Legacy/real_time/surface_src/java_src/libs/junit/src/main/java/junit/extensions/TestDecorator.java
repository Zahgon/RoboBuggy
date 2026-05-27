package junit.extensions;

import junit.framework.Assert;
import junit.framework.Test;
import junit.framework.TestResult;

/**
 * A Decorator for Tests. Use TestDecorator as the base class for defining new
 * test decorators. Test decorator subclasses can be introduced to add behaviour
 * before or after a test is run.
 */
public class TestDecorator extends Assert implements Test {

    protected Test fTest;

    public TestDecorator(Test test) {
        fTest = test;
    }

    /**
     * The basic run behaviour.
     */
    public void basicRun(TestResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int countTestCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run(TestResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Test getTest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
