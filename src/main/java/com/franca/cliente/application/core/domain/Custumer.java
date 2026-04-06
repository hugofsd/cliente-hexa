package com.franca.cliente.application.core.domain;

public class Custumer {

    private String id;

    private String name;

    private Andress andress;

    private String cpf;

    private Boolean isValidCpf;


    public Boolean getValidCpf() {
        return isValidCpf;
    }

    public void setValidCpf(Boolean validCpf) {
        isValidCpf = validCpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Andress getAndress() {
        return andress;
    }

    public void setAndress(Andress andress) {
        this.andress = andress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Custumer() {
        this.isValidCpf = false;
    }

    public Custumer(String id, String name, Andress andress, String cpf, Boolean isValidCpf) {
        this.id = id;
        this.name = name;
        this.andress = andress;
        this.cpf = cpf;
        this.isValidCpf = isValidCpf;
    }
}
