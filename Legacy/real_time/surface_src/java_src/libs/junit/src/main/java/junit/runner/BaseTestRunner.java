package junit.runner;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.text.NumberFormat;
import java.util.Properties;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.TestListener;
import junit.framework.TestSuite;

/**
 * Base class for all test runners.
 * This class was born live on stage in Sardinia during XP2000.
 */
public abstract class BaseTestRunner implements TestListener {

    public static final String SUITE_METHODNAME = "suite";

    private static Properties fPreferences;

    static int fgMaxMessageLength = 500;

    static boolean fgFilterStack = true;

    boolean fLoading = true;

    /*
    * Implementation of TestListener
    */
    public synchronized void startTest(Test test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void setPreferences(Properties preferences) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Properties getPreferences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void savePreferences() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setPreference(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void endTest(Test test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addError(final Test test, final Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addFailure(final Test test, final AssertionFailedError e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TestRunListener implementation
    public abstract void testStarted(String testName);

    public abstract void testEnded(String testName);

    public abstract void testFailed(int status, Test test, Throwable e);

    /**
     * Returns the Test corresponding to the given suite. This is
     * a template method, subclasses override runFailed(), clearStatus().
     */
    public Test getTest(String suiteClassName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the formatted string of the elapsed time.
     */
    public String elapsedTimeAsString(long runTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Processes the command line arguments and
     * returns the name of the suite class to run or null
     */
    protected String processArguments(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the loading behaviour of the test runner
     */
    public void setLoading(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract the class name from a String in VA/Java style
     */
    public String extractClassName(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Truncates a String to the maximum length.
     */
    public static String truncate(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override to define how to handle a failed loading of
     * a test suite.
     */
    protected abstract void runFailed(String message);

    /**
     * Returns the loaded Class for a suite name.
     */
    protected Class<?> loadSuiteClass(String suiteClassName) throws ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clears the status message.
     */
    protected void clearStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean useReloadingTestSuiteLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static File getPreferencesFile() {
        String home = System.getProperty("user.home");
        return new File(home, "junit.properties");
    }

    private static void readPreferences() {
        InputStream is = null;
        try {
            is = new FileInputStream(getPreferencesFile());
            setPreferences(new Properties(getPreferences()));
            getPreferences().load(is);
        } catch (IOException ignored) {
        } finally {
            try {
                if (is != null) {
                    is.close();
                }
            } catch (IOException e1) {
            }
        }
    }

    public static String getPreference(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getPreference(String key, int dflt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a filtered stack trace
     */
    public static String getFilteredTrace(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Filters stack frames from internal JUnit classes
     */
    public static String getFilteredTrace(String stack) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static boolean showStackRaw() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean filterLine(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static {
        fgMaxMessageLength = getPreference("maxmessage", fgMaxMessageLength);
    }
}
