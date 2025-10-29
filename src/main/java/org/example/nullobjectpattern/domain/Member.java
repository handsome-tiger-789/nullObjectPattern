package org.example.nullobjectpattern.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter
@ToString
public class Member implements User {
    private String name;

    @Override
    public String getName() {
        return name;
    }
}
