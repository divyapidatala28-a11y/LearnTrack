package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {
    public static void validatePositiveId(int id, String fieldName) throws InvalidInputException {
        if (id <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than 0.");
        }
    }




        public static void isValidName(String name) {
            if( name != null && !name.trim().matches("[a-zA-Z]+")){
                throw new InvalidInputException( "Invalid name, must be alphabets only.");
            }
        }

        public static void isValidBatch(String batch) {
            if (batch != null && !batch.trim().matches("[a-zA-Z0-9 ]+")) {
                throw new InvalidInputException(batch + " must be alphanumeric only.");

            }
        }


        public static void isValidEmail(String email) {
            if( email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")){
                throw new InvalidInputException(email + " invalid emailid.");
            };
        }



    public static void validateNotBlank(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
    }
}