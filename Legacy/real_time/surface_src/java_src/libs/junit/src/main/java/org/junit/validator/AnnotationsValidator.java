package org.junit.validator;

import static java.util.Collections.singletonList;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.runners.model.Annotatable;
import org.junit.runners.model.FrameworkField;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.TestClass;

/**
 * An {@code AnnotationsValidator} validates all annotations of a test class,
 * including its annotated fields and methods.
 *
 * @since 4.12
 */
public final class AnnotationsValidator implements TestClassValidator {

    private static final List<AnnotatableValidator<?>> VALIDATORS = Arrays.<AnnotatableValidator<?>>asList(new ClassValidator(), new MethodValidator(), new FieldValidator());

    /**
     * Validate all annotations of the specified test class that are be
     * annotated with {@link ValidateWith}.
     *
     * @param testClass
     *            the {@link TestClass} that is validated.
     * @return the errors found by the validator.
     */
    public List<Exception> validateTestClass(TestClass testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static abstract class AnnotatableValidator<T extends Annotatable> {

        private static final AnnotationValidatorFactory ANNOTATION_VALIDATOR_FACTORY = new AnnotationValidatorFactory();

        abstract Iterable<T> getAnnotatablesForTestClass(TestClass testClass);

        abstract List<Exception> validateAnnotatable(AnnotationValidator validator, T annotatable);

        public List<Exception> validateTestClass(TestClass testClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private List<Exception> validateAnnotatable(T annotatable) {
            List<Exception> validationErrors = new ArrayList<Exception>();
            for (Annotation annotation : annotatable.getAnnotations()) {
                Class<? extends Annotation> annotationType = annotation.annotationType();
                ValidateWith validateWith = annotationType.getAnnotation(ValidateWith.class);
                if (validateWith != null) {
                    AnnotationValidator annotationValidator = ANNOTATION_VALIDATOR_FACTORY.createAnnotationValidator(validateWith);
                    List<Exception> errors = validateAnnotatable(annotationValidator, annotatable);
                    validationErrors.addAll(errors);
                }
            }
            return validationErrors;
        }
    }

    private static class ClassValidator extends AnnotatableValidator<TestClass> {

        @Override
        Iterable<TestClass> getAnnotatablesForTestClass(TestClass testClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        List<Exception> validateAnnotatable(AnnotationValidator validator, TestClass testClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class MethodValidator extends AnnotatableValidator<FrameworkMethod> {

        @Override
        Iterable<FrameworkMethod> getAnnotatablesForTestClass(TestClass testClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        List<Exception> validateAnnotatable(AnnotationValidator validator, FrameworkMethod method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class FieldValidator extends AnnotatableValidator<FrameworkField> {

        @Override
        Iterable<FrameworkField> getAnnotatablesForTestClass(TestClass testClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        List<Exception> validateAnnotatable(AnnotationValidator validator, FrameworkField field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
