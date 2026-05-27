package org.junit.internal.builders;

import java.util.Arrays;
import java.util.List;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

public class AllDefaultPossibilitiesBuilder extends RunnerBuilder {

    private final boolean canUseSuiteMethod;

    public AllDefaultPossibilitiesBuilder(boolean canUseSuiteMethod) {
        this.canUseSuiteMethod = canUseSuiteMethod;
    }

    @Override
    public Runner runnerForClass(Class<?> testClass) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JUnit4Builder junit4Builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JUnit3Builder junit3Builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected AnnotatedBuilder annotatedBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected IgnoredBuilder ignoredBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RunnerBuilder suiteMethodBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
