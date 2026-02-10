package andreapascarella.u5d7.payloads;

public class NewUserPayload {

    private String name;

    private String surname;

    private String email;

    private String password;

    private int age;

    @Override
    public String toString() {
        return "NewUserPayload{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                '}';
    }
}
