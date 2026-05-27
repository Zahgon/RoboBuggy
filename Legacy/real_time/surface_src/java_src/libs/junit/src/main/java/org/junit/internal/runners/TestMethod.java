package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.Test.None;
import org.junit.runners.BlockJUnit4ClassRunner;

/**
 * @deprecated Included for backwards compatibility with JUnit 4.4. Will be
 *             removed in the next major release. Please use
 *             {@link BlockJUnit4ClassRunner} in place of {@link JUnit4ClassRunner}.
 */
@Deprecated
public class TestMethod {

    private final Method method;

    private TestClass testClass;

    public TestMethod(Method method, TestClass testClass) {
        this.method = method;
        this.testClass = testClass;
    }

    public boolean isIgnored() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Class<? extends Throwable> getExpectedException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isUnexpected(Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean expectsException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Method> getBefores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Method> getAfters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invoke(Object test) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
