package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import org.junit.runners.BlockJUnit4ClassRunner;

/**
 * Represents a field on a test class (currently used only for Rules in
 * {@link BlockJUnit4ClassRunner}, but custom runners can make other uses)
 *
 * @since 4.7
 */
public class FrameworkField extends FrameworkMember<FrameworkField> {

    private final Field field;

    FrameworkField(Field field) {
        if (field == null) {
            throw new NullPointerException("FrameworkField cannot be created without an underlying field.");
        }
        this.field = field;
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Annotation[] getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Annotation> T getAnnotation(Class<T> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isShadowedBy(FrameworkField otherMember) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected int getModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the underlying java Field
     */
    public Field getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the underlying Java Field type
     * @see java.lang.reflect.Field#getType()
     */
    @Override
    public Class<?> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getDeclaringClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Attempts to retrieve the value of this field on {@code target}
     */
    public Object get(Object target) throws IllegalArgumentException, IllegalAccessException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
