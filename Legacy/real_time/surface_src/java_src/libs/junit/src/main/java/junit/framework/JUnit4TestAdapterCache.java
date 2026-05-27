package junit.framework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;
import org.junit.runner.notification.RunNotifier;

public class JUnit4TestAdapterCache extends HashMap<Description, Test> {

    private static final long serialVersionUID = 1L;

    private static final JUnit4TestAdapterCache fInstance = new JUnit4TestAdapterCache();

    public static JUnit4TestAdapterCache getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Test asTest(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Test createTest(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RunNotifier getNotifier(final TestResult result, final JUnit4TestAdapter adapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Test> asTestList(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
