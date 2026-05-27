package org.junit.runner.notification;

import org.junit.runner.Description;
import org.junit.runner.Result;

/**
 * Thread-safe decorator for {@link RunListener} implementations that synchronizes
 * calls to the delegate.
 *
 * <p>This class synchronizes all listener calls on a RunNotifier instance. This is done because
 * prior to JUnit 4.12, all listeners were called in a synchronized block in RunNotifier,
 * so no two listeners were ever called concurrently. If we instead made the methods here
 * sychronized, clients that added multiple listeners that called common code might see
 * issues due to the reduced synchronization.
 *
 * @author Tibor Digana (tibor17)
 * @author Kevin Cooney (kcooney)
 * @since 4.12
 *
 * @see RunNotifier
 */
@RunListener.ThreadSafe
final class SynchronizedRunListener extends RunListener {

    private final RunListener listener;

    private final Object monitor;

    SynchronizedRunListener(RunListener listener, Object monitor) {
        this.listener = listener;
        this.monitor = monitor;
    }

    @Override
    public void testRunStarted(Description description) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testRunFinished(Result result) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testStarted(Description description) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testFinished(Description description) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testFailure(Failure failure) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testAssumptionFailure(Failure failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testIgnored(Description description) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
