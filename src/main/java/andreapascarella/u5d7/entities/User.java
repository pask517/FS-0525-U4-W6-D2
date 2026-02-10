package andreapascarella.u5d7.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class User {

    private long id;

    private String name;

    private String surname;

    private String email;

    private String password;

    private int age;

    public User(String name, int age, String password, String email, String surname) {
        this.name = name;
        this.age = age;
        this.password = password;
        this.email = email;
        this.surname = surname;
    }
}
