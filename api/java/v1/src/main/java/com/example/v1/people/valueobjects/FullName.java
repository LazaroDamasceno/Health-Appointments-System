package com.example.v1.people.valueobjects;

import com.example.v1.exceptions.RequiredDataException;

public record FullName(
        String firstName,
        String middleName,
        String lastName
) {
    public FullName {
        if (firstName == null || firstName.isBlank()) {
            throw new RequiredDataException("First name is required.");
        }

        if (lastName == null || lastName.isBlank()) {
            throw new RequiredDataException("Last name is required.");
        }

        firstName = firstName.trim();
        middleName = middleName == null || middleName.isBlank()
                ? null
                : middleName.trim();
        lastName = lastName.trim();
    }
}
