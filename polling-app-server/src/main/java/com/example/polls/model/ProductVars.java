package com.example.polls.model;


import javax.persistence.*;

@Entity
public class ProductVars {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modem;
    private String decodeur;
    private String[] test;  // For storing tests like Bluetooth, 2G, 5G, etc.
    private String status;  // OK, NOT OK
    private String reportUrl;  // Link to PDF/Text Report

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModem() {
        return modem;
    }

    public void setModem(String modem) {
        this.modem = modem;
    }

    public String getDecodeur() {
        return decodeur;
    }

    public void setDecodeur(String decodeur) {
        this.decodeur = decodeur;
    }

    public String[] getTest() {
        return test;
    }

    public void setTest(String[] test) {
        this.test = test;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReportUrl() {
        return reportUrl;
    }

    public void setReportUrl(String reportUrl) {
        this.reportUrl = reportUrl;
    }

    public ProductVars() {
    }
}
