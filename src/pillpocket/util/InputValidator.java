package pillpocket.util;

import pillpocket.exception.InvalidInputException;

public class InputValidator {

    public static void validateText(
            String value,
            String fieldName
    ) {

        if (value == null || value.trim().isEmpty()) {

            throw new InvalidInputException(
                    fieldName + "은(는) 비어 있을 수 없습니다."
            );
        }
    }



    public static void validatePositiveInt(
            int value,
            String fieldName
    ) {

        if (value <= 0) {

            throw new InvalidInputException(
                    fieldName + "은(는) 1 이상이어야 합니다."
            );
        }
    }



    public static void validateNonNegativeInt(
            int value,
            String fieldName
    ) {

        if (value < 0) {

            throw new InvalidInputException(
                    fieldName + "은(는) 0 이상이어야 합니다."
            );
        }
    }



    public static void validatePositiveDouble(
            double value,
            String fieldName
    ) {

        if (value <= 0) {

            throw new InvalidInputException(
                    fieldName + "은(는) 0보다 커야 합니다."
            );
        }
    }



    public static void validateNonNegativeDouble(
            double value,
            String fieldName
    ) {

        if (value < 0) {

            throw new InvalidInputException(
                    fieldName + "은(는) 0 이상이어야 합니다."
            );
        }
    }
}