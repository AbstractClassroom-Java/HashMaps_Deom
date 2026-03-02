package io.github.nathanjrussell;

import java.util.HashMap;

public record University(
        int idNum,
        String name,
        String address,
        String state,
        String zipCode,
        HashMap<String, PersonalInfo> studentLookup
) {
}
