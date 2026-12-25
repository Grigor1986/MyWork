package patterns.builder;

import java.util.ArrayList;
import java.util.List;

public class Director {

    public Builder createJunior(Builder builder) {
        List<String> hardSkills = new ArrayList<>();
        hardSkills.add("Java Core");
        hardSkills.add("OS Windows");
        hardSkills.add("NotePad++");
        builder.setHardSkills(hardSkills);
        List<String> softSkills = new ArrayList<>();
        softSkills.add("Трдоголик");
        softSkills.add("Веселый");
        softSkills.add("Пытливый");
        builder.setSoftSkills(softSkills);
        return builder;
    }

    public Builder createMiddle(Builder builder) {
        List<String> hardSkills = new ArrayList<>();
        hardSkills.add("Java EE");
        hardSkills.add("OS Linux");
        hardSkills.add("Office++");
        builder.setHardSkills(hardSkills);
        List<String> softSkills = new ArrayList<>();
        softSkills.add("Спокойный");
        softSkills.add("Рассудительный");
        softSkills.add("Коммуникабельный");
        builder.setSoftSkills(softSkills);
        return builder;
    }
}
