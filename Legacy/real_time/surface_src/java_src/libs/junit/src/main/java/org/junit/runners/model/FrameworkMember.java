package org.junit.runners.model;

import java.lang.reflect.Modifier;
import java.util.List;

/**
 * Parent class for {@link FrameworkField} and {@link FrameworkMethod}
 *
 * @since 4.7
 */
public abstract class FrameworkMember<T extends FrameworkMember<T>> implements Annotatable {

    abstract boolean isShadowedBy(T otherMember);

    boolean isShadowedBy(List<T> members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract int getModifiers();

    /**
     * Returns true if this member is static, false if not.
     */
    public boolean isStatic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if this member is public, false if not.
     */
    public boolean isPublic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract String getName();

    public abstract Class<?> getType();

    public abstract Class<?> getDeclaringClass();
}
