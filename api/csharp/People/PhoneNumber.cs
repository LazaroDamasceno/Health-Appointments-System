using System.Text.RegularExpressions;
using Exceptions;

namespace People;

internal sealed partial record PhoneNumber
{
    public string Value { get; private init; }

    private PhoneNumber(string phoneNumber)
    {
        if (string.IsNullOrWhiteSpace(phoneNumber))
        {
            throw new RequiredDataException("Phone number is required.");
        }

        var phoneNumberTrimmed = phoneNumber.Trim();
        if (!PhoneNumberRegex().IsMatch(phoneNumberTrimmed))
        {
            throw new InvalidFormatException("Phone number is invalid.");
        }

        Value = phoneNumberTrimmed;
    }

    [GeneratedRegex("^\\d{11}$")]
    private static partial Regex PhoneNumberRegex();

    public static PhoneNumber Create(string phoneNumber)
    {
        return new PhoneNumber(phoneNumber);
    }
}