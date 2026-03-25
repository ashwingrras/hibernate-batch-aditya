package org.example.relations_with_annotations.one_to_one;

import javax.persistence.*;

@Entity
@Table(name = "employee_3")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    //@OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
    /*@OneToOne(cascade = CascadeType.ALL)
    private Address address;*/

    // getters and setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /*public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }*/
}

