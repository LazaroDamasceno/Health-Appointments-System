using System.Text.RegularExpressions;
using Exceptions;

namespace People;

internal sealed partial record Identifier
{
    public string Value { get; private init; }
    
    private Identifier(string identifier)
    {
        if (string.IsNullOrWhiteSpace(identifier))
        {
            throw new RequiredDataException("Identifier is required.");
        }
        
        var identifierTrimmed = identifier.Trim();
        if (!IdPattern().IsMatch(identifierTrimmed))
        {
            throw new InvalidFormatException("Identifier is invalid.");
        }

        Value = identifierTrimmed.ToUpperInvariant();
    }

    [GeneratedRegex("^[A-Z]{2}\\d{11}[A-Z]$")]
    private static partial Regex IdPattern();

    public static Identifier Create(string identifier)
    {
        return new Identifier(identifier);
    }
}