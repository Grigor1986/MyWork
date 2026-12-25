package patterns.builder;

public class BuilderTest {
    public static void main(String[] args) {
        Builder builder = new ProgrammerBuilder();
        Director director = new Director();
        builder = director.createJunior(builder);
        builder.setFirstName("Иван");
        builder.setLastName("Иванов");
        System.out.println(builder.createProgrammer());
    }
}
