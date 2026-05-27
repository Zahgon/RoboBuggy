package org.junit.runner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.internal.Classes;
import org.junit.runner.FilterFactory.FilterNotCreatedException;
import org.junit.runner.manipulation.Filter;
import org.junit.runners.model.InitializationError;

class JUnitCommandLineParseResult {

    private final List<String> filterSpecs = new ArrayList<String>();

    private final List<Class<?>> classes = new ArrayList<Class<?>>();

    private final List<Throwable> parserErrors = new ArrayList<Throwable>();

    /**
     * Do not use. Testing purposes only.
     */
    JUnitCommandLineParseResult() {
    }

    /**
     * Returns filter specs parsed from command line.
     */
    public List<String> getFilterSpecs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns test classes parsed from command line.
     */
    public List<Class<?>> getClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the arguments.
     *
     * @param args Arguments
     */
    public static JUnitCommandLineParseResult parse(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void parseArgs(String[] args) {
        parseParameters(parseOptions(args));
    }

    String[] parseOptions(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String[] copyArray(String[] args, int from, int to) {
        ArrayList<String> result = new ArrayList<String>();
        for (int j = from; j != to; ++j) {
            result.add(args[j]);
        }
        return result.toArray(new String[result.size()]);
    }

    void parseParameters(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Request errorReport(Throwable cause) {
        return Request.errorReport(JUnitCommandLineParseResult.class, cause);
    }

    /**
     * Creates a {@link Request}.
     *
     * @param computer {@link Computer} to be used.
     */
    public Request createRequest(Computer computer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Request applyFilterSpecs(Request request) {
        try {
            for (String filterSpec : filterSpecs) {
                Filter filter = FilterFactories.createFilterFromFilterSpec(request, filterSpec);
                request = request.filterWith(filter);
            }
            return request;
        } catch (FilterNotCreatedException e) {
            return errorReport(e);
        }
    }

    /**
     * Exception used if there's a problem parsing the command line.
     */
    public static class CommandLineParserError extends Exception {

        private static final long serialVersionUID = 1L;

        public CommandLineParserError(String message) {
            super(message);
        }
    }
}
