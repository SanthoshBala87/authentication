package com.balasanthosh.enterpriseauthentication.utilities;

import com.balasanthosh.enterpriseauthentication.exception.InvalidDataException;
import org.apache.commons.lang3.StringUtils;

public final class Validation {
    private Validation() {
    }

    //Checking object is null or not null
    public static void isNull(Object object) {
        if (object == null) {
            throw new InvalidDataException("Enter a valid details");
        }
    }

    //Checking strings are null,empty("") and whitespaces(" ")
    public static void validateString(String string) {
        if (StringUtils.isBlank(string)) {
            throw new InvalidDataException("Enter a valid details");
        }
    }

}
