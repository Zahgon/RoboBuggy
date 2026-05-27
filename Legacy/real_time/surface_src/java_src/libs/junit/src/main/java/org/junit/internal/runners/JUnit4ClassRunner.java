package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.BlockJUnit4ClassRunner;

/**
 * @deprecated Included for backwards compatibility with JUnit 4.4. Will be
 *             removed in the next major release. Please use
 *             {@link BlockJUnit4ClassRunner} in place of {@link JUnit4ClassRunner}.
 */
@Deprecated
public class JUnit4ClassRunner extends Runner implements Filterable, Sortable {

    private final List<Method> testMethods;

    private TestClass testClass;

    public JUnit4ClassRunner(Class<?> klass) throws InitializationError {
        testClass = new TestClass(klass);
        testMethods = getTestMethods();
        validate();
    }

    protected List<Method> getTestMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validate() throws InitializationError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(final RunNotifier notifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void runMethods(final RunNotifier notifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Description getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Annotation[] classAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object createTest() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void invokeTestMethod(Method method, RunNotifier notifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void testAborted(RunNotifier notifier, Description description, Throwable e) {
        notifier.fireTestStarted(description);
        notifier.fireTestFailure(new Failure(description, e));
        notifier.fireTestFinished(description);
    }

    protected TestMethod wrapMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String testName(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Description methodDescription(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Annotation[] testAnnotations(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filter(Filter filter) throws NoTestsRemainException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sort(final Sorter sorter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TestClass getTestClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
