package io.github.nathanjrussell;

public enum Position {
    FACULTY("Faculty"),
    STUDENT("Student");

    private final String position;

    Position(String position) {
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public String toString() {
        return "Label : " +  position;
    }
}
