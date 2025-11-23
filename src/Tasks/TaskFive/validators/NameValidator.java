package Tasks.TaskFive.validators;


import Tasks.TaskFive.exceptions.ValidateException;
import Tasks.TaskFive.exceptions.ValidateNameException;

public class NameValidator implements Validator {
    @Override
    public void validate(String value) throws ValidateException {
        if (value == null || value.isEmpty()) {
            throw new ValidateNameException("Имя не должно быть пустым");
        }
    }
}
