package com.example.v1.people.valueobjects;

import com.example.v1.exceptions.InvalidFormatException;
import com.example.v1.exceptions.RequiredDataException;

import java.util.regex.Pattern;

public record PhoneNumber(String value) {
    private static final Pattern phoneNumberPattern = Pattern.compile("^\\d{11}$");

    public PhoneNumber {
        if (value == null || value.isBlank()) {
            throw new RequiredDataException("Phone number is required.");
        }

        var phoneNumberTrimmed = value.trim();
        if (!phoneNumberPattern.matcher(phoneNumberTrimmed).matches()) {
            throw new InvalidFormatException("Phone number is invalid.");
        }

        value = phoneNumberTrimmed;
    }
}
