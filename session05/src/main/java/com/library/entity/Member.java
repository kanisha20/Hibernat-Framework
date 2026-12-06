package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "members")
public class Member {
    @Id
    private Long id;
    private String name;

    @OneToMany(mappedBy = "member")
    private Set<Loan> loans = new LinkedHashSet<>();

    public Member() {}
    public Long getId() { return id; }
    public String getName() { return name; }
    public Set<Loan> getLoans() { return loans; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
}
