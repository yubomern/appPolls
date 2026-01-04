package com.example.polls.model;


import com.example.polls.model.audit.DateAudit;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Product extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLigneNumber() {
        return ligneNumber;
    }

    public void setLigneNumber(String ligneNumber) {
        this.ligneNumber = ligneNumber;
    }

    public String getLigne12() {
        return ligne12;
    }

    public void setLigne12(String ligne12) {
        this.ligne12 = ligne12;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public ProductVars getProductVars() {
        return productVars;
    }

    public void setProductVars(ProductVars productVars) {
        this.productVars = productVars;
    }

    public Product(String image, Long id, String prodName, String serie, String serialNumber, String description, String cover, String type, String ligneNumber, String ligne12, String reference, LocalDate creationDate, Vendor vendor, Category category, ProductVars productVars) {
        this.image = image;
        this.id = id;
        this.prodName = prodName;
        this.serie = serie;
        this.serialNumber = serialNumber;
        this.description = description;
        this.cover = cover;
        this.type = type;
        this.ligneNumber = ligneNumber;
        this.ligne12 = ligne12;
        this.reference = reference;
        this.creationDate = creationDate;
        this.vendor = vendor;
        this.category = category;
        this.productVars = productVars;
    }

    private String prodName;
    private String serie;
    private String serialNumber;
    private String description;
    private String image;
    private String cover;
    private String type;  // e.g., BBS AVS
    private String ligneNumber;
    private String ligne12;
    private String reference;
    private LocalDate creationDate;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private Vendor vendor;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToOne
    private ProductVars productVars;

    // getters and setters
}
