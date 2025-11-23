package Tasks.TaskFive.validators;


import Tasks.TaskFive.exceptions.ValidateException;

public interface Validator {
    void validate(String value) throws ValidateException;
}
