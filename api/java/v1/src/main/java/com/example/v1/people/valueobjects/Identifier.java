package com.example.v1.people.valueobjects;

import com.example.v1.exceptions.InvalidFormatException;
import com.example.v1.exceptions.RequiredDataException;

import java.util.Locale;
import java.util.regex.Pattern;

public record Identifier(String value) {

    private static final Pattern IdentifierPattern = Pattern.compile("^[A-Z]{2}\\d{6}[A-Z]$");

    public Identifier {
        if (value == null || value.isBlank()) {
            throw new RequiredDataException("Identifier is required.");
        }

        var identifierTrimmed = value.trim();
        if (!IdentifierPattern.matcher(identifierTrimmed).matches()) {
            throw new InvalidFormatException("Identifier is invalid.");
        }

        value = identifierTrimmed.toUpperCase(Locale.getDefault());
    }
}
