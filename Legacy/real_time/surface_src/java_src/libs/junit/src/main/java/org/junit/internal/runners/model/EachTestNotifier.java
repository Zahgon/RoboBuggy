package org.junit.internal.runners.model;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.MultipleFailureException;

public class EachTestNotifier {

    private final RunNotifier notifier;

    private final Description description;

    public EachTestNotifier(RunNotifier notifier, Description description) {
        this.notifier = notifier;
        this.description = description;
    }

    public void addFailure(Throwable targetException) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addMultipleFailureException(MultipleFailureException mfe) {
        for (Throwable each : mfe.getFailures()) {
            addFailure(each);
        }
    }

    public void addFailedAssumption(AssumptionViolatedException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fireTestFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fireTestStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fireTestIgnored() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
