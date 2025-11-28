package util;


import exception.ValidationException;

@FunctionalInterface
public interface Validation<T> {      // T is generic type
    void validate(T value)throws ValidationException;
}
