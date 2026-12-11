using Exceptions;

namespace People;

internal sealed record FullName
{
    public string FirstName { get; }
    public string? MiddleName { get; }
    public string LastName { get; }

    public FullName(string firstName, string? middleName, string lastName)
    {
        if (string.IsNullOrWhiteSpace(firstName))
        {
            throw new RequiredDataException("First name is required.");
        }

        if (string.IsNullOrWhiteSpace(lastName))
        {
            throw new RequiredDataException("Last name is required.");
        }
        
        FirstName = firstName.Trim();
        MiddleName = string.IsNullOrWhiteSpace(middleName)
            ? null
            : middleName.Trim();
        LastName = lastName.Trim();
    }

    public static FullName Create(string firstName, string? middleName, string lastName)
    {
        return new FullName(firstName, middleName, lastName);
    }
}