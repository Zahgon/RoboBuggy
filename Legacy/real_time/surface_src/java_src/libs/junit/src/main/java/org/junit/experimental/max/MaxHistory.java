package org.junit.experimental.max;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/**
 * Stores a subset of the history of each test:
 * <ul>
 * <li>Last failure timestamp
 * <li>Duration of last execution
 * </ul>
 */
public class MaxHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Loads a {@link MaxHistory} from {@code file}, or generates a new one that
     * will be saved to {@code file}.
     */
    public static MaxHistory forFolder(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static MaxHistory readHistory(File storedResults) throws CouldNotReadCoreException {
        try {
            FileInputStream file = new FileInputStream(storedResults);
            try {
                ObjectInputStream stream = new ObjectInputStream(file);
                try {
                    return (MaxHistory) stream.readObject();
                } finally {
                    stream.close();
                }
            } finally {
                file.close();
            }
        } catch (Exception e) {
            throw new CouldNotReadCoreException(e);
        }
    }

    /*
     * We have to use the f prefix until the next major release to ensure
     * serialization compatibility. 
     * See https://github.com/junit-team/junit/issues/976
     */
    private final Map<String, Long> fDurations = new HashMap<String, Long>();

    private final Map<String, Long> fFailureTimestamps = new HashMap<String, Long>();

    private final File fHistoryStore;

    private MaxHistory(File storedResults) {
        fHistoryStore = storedResults;
    }

    private void save() throws IOException {
        ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(fHistoryStore));
        stream.writeObject(this);
        stream.close();
    }

    Long getFailureTimestamp(Description key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void putTestFailureTimestamp(Description key, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isNewTest(Description key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Long getTestDuration(Description key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void putTestDuration(Description description, long duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final class RememberingListener extends RunListener {

        private long overallStart = System.currentTimeMillis();

        private Map<Description, Long> starts = new HashMap<Description, Long>();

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
        public void testRunFinished(Result result) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class TestComparator implements Comparator<Description> {

        public int compare(Description o1, Description o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Long getFailure(Description key) {
            Long result = getFailureTimestamp(key);
            if (result == null) {
                // 0 = "never failed (that I know about)"
                return 0L;
            }
            return result;
        }
    }

    /**
     * @return a listener that will update this history based on the test
     *         results reported.
     */
    public RunListener listener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return a comparator that ranks tests based on the JUnit Max sorting
     *         rules, as described in the {@link MaxCore} class comment.
     */
    public Comparator<Description> testComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
