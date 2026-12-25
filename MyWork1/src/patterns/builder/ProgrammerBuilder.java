package patterns.builder;

import java.util.List;

public class ProgrammerBuilder implements Builder {
    private String firstName;
    private String lastName;
    private int age;
    private List<String> hardSkills;
    private List<String> softSkills;

    @Override
    public void setFirstName(String firstName) {

    }

    @Override
    public void setLastName(String lastName) {

    }

    @Override
    public void setAge(int age) {

    }

    @Override
    public void setHardSkills(List<String> hardSkills) {

    }

    @Override
    public void setSoftSkills(List<String> softSkills) {

    }

    @Override
    public Programmer createProgrammer() {
        return new Programmer(firstName, lastName, age, hardSkills, softSkills);
    }
}
