
package com.Spring.carRental.model;

import jakarta.persistence.*; // JPA database annotations.
import lombok.Getter; // Automatically generates getters.
import lombok.Setter; // Automatically generates setters.
import lombok.AccessLevel;

@Entity // Stores Customer in a database table.
@Getter
@Setter
public class Customer {

    @Id // Primary key.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database generates the ID.
    @Setter(AccessLevel.NONE) // No setter for the generated ID.
    private Long id;

    private String name;
    private String email;
    private String pNum;

    // Empty constructor required by JPA.
    protected Customer() {
    }

    // Constructor without ID because the database generates it.
    public Customer(String name, String email, String pNum) {
        setName(name);
        setEmail(email);
        this.pNum = pNum;
    }

    // if the cx was not null and the trimmed name was not empty ,gimme trimmed result
    // Otherwise, return "INVALID CUSTOMER NAME!"
    public void setName(String name) {
        this.name = (name != null && !name.trim().isEmpty())
                ? name.trim()
                : "INVALID CUSTOMER NAME!";
    }


    // if the cx was not null and the trimmed name was not empty ,gimme trimmed result
    // Otherwise, return "INVALID CUSTOMER NAME!"
    public void setEmail(String email) {
        this.email = (email != null && email.contains("@"))
                ? email.trim()
                : "INVALID CUSTOMER EMAIL";
    }

    @Override
    public String toString() {
        return "Id:" + id +
                " | Name: " + name +
                " | E-mail: " + email +
                " | Phone-Number: " + pNum;
    }

}
