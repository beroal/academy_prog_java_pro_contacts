package ua.in.beroal.academy.prog.pro.contacts.model;

import java.util.Optional;
import java.util.function.Consumer;
import ua.in.beroal.academy.prog.pro.contacts.EntityWriteMode;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;

public class Util {

    private static <T> T fieldDtoToEntity(Optional<T> field) throws AbsentFieldDtoException {
        if (field == null) {
            throw new AbsentFieldDtoException();
        }
        return field.orElse(null);
    }

    private static <T> void setForUpdate(Optional<T> field, Consumer<T> setter) {
        if (field != null) {
            setter.accept(field.orElse(null));
        }
    }

    public static <T> void setFromDto(
            EntityWriteMode w,
            Optional<T> field,
            Consumer<T> setter
    ) throws DtoException {
        switch (w) {
            case INSERT ->
                setter.accept(fieldDtoToEntity(field));
            case UPDATE ->
                setForUpdate(field, setter);
            default ->
                throw new AssertionError();
        }
    }

}
