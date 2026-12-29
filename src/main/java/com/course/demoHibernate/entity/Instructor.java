package com.course.demoHibernate.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_instructor")
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name="email")
    private String email;
    
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "instruction_details_id")
    InstructionDetails instructionDetails;

    public Instructor() {}
    public Instructor(String name, String email, InstructionDetails instructionDetails) {
        this.name = name;
        this.email = email;
        this.instructionDetails = instructionDetails;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public InstructionDetails getInstructionDetails() {
        return instructionDetails;
    }

    public void setInstructionDetails(InstructionDetails instructionDetails) {
        this.instructionDetails = instructionDetails;
    }

    public void obterDescricao() {
        
        if (this.getId()!=null) System.out.println("Instructor ["+this.getId()+"]");
        else System.out.println("Instructor [Não criado]");

        System.out.println("Nome:"+this.getName());
        System.out.println("Email:"+this.getEmail());

        if (this.getInstructionDetails()!=null) this.getInstructionDetails().obterDescricao();
    }
}
