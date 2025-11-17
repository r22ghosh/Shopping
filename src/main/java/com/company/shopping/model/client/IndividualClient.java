package com.company.shopping.model.client;

public class IndividualClient extends Client {
    private final String firstName;
    private final String lastName;

    public IndividualClient(Long id, String firstName, String lastName) {
        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}