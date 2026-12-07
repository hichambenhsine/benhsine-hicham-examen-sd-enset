package io.github.hichambenhsine.beneficiary.query.entities;

import jakarta.persistence.*;
import io.github.hichambenhsine.commonapi.enums.BeneficiaryType;

@Entity
@Table(name = "beneficiaries")
public class BeneficiaryEntity {
    @Id
    private String id;
    private String nom;
    private String prenom;
    @Column(unique = true, nullable = false)
    private String rib;
    @Enumerated(EnumType.STRING)
    private BeneficiaryType type;

    public BeneficiaryEntity() {}

    public BeneficiaryEntity(String id, String nom, String prenom, String rib, BeneficiaryType type) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.rib = rib;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getRib() { return rib; }
    public void setRib(String rib) { this.rib = rib; }
    public BeneficiaryType getType() { return type; }
    public void setType(BeneficiaryType type) { this.type = type; }
}
