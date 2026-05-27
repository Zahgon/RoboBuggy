package org.junit.internal.builders;

import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.RunNotifier;

public class IgnoredClassRunner extends Runner {

    private final Class<?> clazz;

    public IgnoredClassRunner(Class<?> testClass) {
        clazz = testClass;
    }

    @Override
    public void run(RunNotifier notifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Description getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
