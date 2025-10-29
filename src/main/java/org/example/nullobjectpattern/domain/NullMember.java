package org.example.nullobjectpattern.domain;

public class NullMember implements User {

    @Override
    public String getName() {
        return "Unknown";
    }
}
