package org.junit.internal;

import org.junit.Assert;

public class InexactComparisonCriteria extends ComparisonCriteria {

    public Object fDelta;

    public InexactComparisonCriteria(double delta) {
        fDelta = delta;
    }

    public InexactComparisonCriteria(float delta) {
        fDelta = delta;
    }

    @Override
    protected void assertElementsEqual(Object expected, Object actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
