package org.junit.internal.builders;

import org.junit.internal.runners.SuiteMethod;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

public class SuiteMethodBuilder extends RunnerBuilder {

    @Override
    public Runner runnerForClass(Class<?> each) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSuiteMethod(Class<?> testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
