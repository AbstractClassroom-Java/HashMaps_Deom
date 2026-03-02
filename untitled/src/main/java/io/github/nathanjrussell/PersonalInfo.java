package io.github.nathanjrussell;

public record PersonalInfo(
        String firstName,
        String lastName,
        String state,
        String zipCode
) {

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(firstName).append(" ").append(lastName).append("\n");
        sb.append(state).append(" ").append(zipCode);
        return sb.toString();
    }
}
