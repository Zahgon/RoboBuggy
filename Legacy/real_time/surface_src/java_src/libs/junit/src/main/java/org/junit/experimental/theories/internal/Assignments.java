package org.junit.experimental.theories.internal;

import static java.util.Collections.emptyList;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.experimental.theories.ParameterSupplier;
import org.junit.experimental.theories.ParametersSuppliedBy;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException;
import org.junit.runners.model.TestClass;

/**
 * A potentially incomplete list of value assignments for a method's formal
 * parameters
 */
public class Assignments {

    private final List<PotentialAssignment> assigned;

    private final List<ParameterSignature> unassigned;

    private final TestClass clazz;

    private Assignments(List<PotentialAssignment> assigned, List<ParameterSignature> unassigned, TestClass clazz) {
        this.unassigned = unassigned;
        this.assigned = assigned;
        this.clazz = clazz;
    }

    /**
     * Returns a new assignment list for {@code testMethod}, with no params
     * assigned.
     */
    public static Assignments allUnassigned(Method testMethod, TestClass testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParameterSignature nextUnassigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Assignments assignNext(PotentialAssignment source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getActualValues(int start, int stop) throws CouldNotGenerateValueException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PotentialAssignment> potentialsForNextUnassigned() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<PotentialAssignment> generateAssignmentsFromTypeAlone(ParameterSignature unassigned) {
        Class<?> paramType = unassigned.getType();
        if (paramType.isEnum()) {
            return new EnumSupplier(paramType).getValueSources(unassigned);
        } else if (paramType.equals(Boolean.class) || paramType.equals(boolean.class)) {
            return new BooleanSupplier().getValueSources(unassigned);
        } else {
            return emptyList();
        }
    }

    private ParameterSupplier getSupplier(ParameterSignature unassigned) throws Exception {
        ParametersSuppliedBy annotation = unassigned.findDeepAnnotation(ParametersSuppliedBy.class);
        if (annotation != null) {
            return buildParameterSupplierFromClass(annotation.value());
        } else {
            return new AllMembersSupplier(clazz);
        }
    }

    private ParameterSupplier buildParameterSupplierFromClass(Class<? extends ParameterSupplier> cls) throws Exception {
        Constructor<?>[] supplierConstructors = cls.getConstructors();
        for (Constructor<?> constructor : supplierConstructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(TestClass.class)) {
                return (ParameterSupplier) constructor.newInstance(clazz);
            }
        }
        return cls.newInstance();
    }

    public Object[] getConstructorArguments() throws CouldNotGenerateValueException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getMethodArguments() throws CouldNotGenerateValueException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getAllArguments() throws CouldNotGenerateValueException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getConstructorParameterCount() {
        List<ParameterSignature> signatures = ParameterSignature.signatures(clazz.getOnlyConstructor());
        int constructorParameterCount = signatures.size();
        return constructorParameterCount;
    }

    public Object[] getArgumentStrings(boolean nullsOk) throws CouldNotGenerateValueException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
