package org.junit.internal.builders;

import org.junit.internal.runners.JUnit38ClassRunner;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

public class JUnit3Builder extends RunnerBuilder {

    @Override
    public Runner runnerForClass(Class<?> testClass) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isPre4Test(Class<?> testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
