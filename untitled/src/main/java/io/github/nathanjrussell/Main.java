package io.github.nathanjrussell;

import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PersonalInfo nate = new PersonalInfo("Nathan", "Russell", "TN", "37013");
        PersonalInfo john = new PersonalInfo("John", "Doe", "TN", "37013");
        HashMap<String,PersonalInfo> ssnLookup = new HashMap<>();
        ssnLookup.put("444-22-1111",nate);
        ssnLookup.put("111-44-3434", john);

        System.out.println(ssnLookup.get("444-22-1111"));

        HashMap<PersonalInfo,Position> positionLookup = new HashMap<>();

        positionLookup.put(nate, Position.FACULTY);
        positionLookup.put(john, Position.STUDENT);

        System.out.println(positionLookup.get(nate));

        University uofl = new University(198098, "University of Louisville", "2301 S 3rd St", "KY", "40292", ssnLookup);

        HashMap<Integer, University> universityLookup = new HashMap<>();
        universityLookup.put(uofl.idNum(), uofl);
        universityLookup.get(198098).studentLookup().put("555-55-5555", new PersonalInfo("Jane", "Smith", "KY", "40292"));
    }
}