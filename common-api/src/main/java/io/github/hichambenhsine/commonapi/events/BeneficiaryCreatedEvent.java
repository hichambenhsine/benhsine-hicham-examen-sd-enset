package io.github.hichambenhsine.commonapi.events;

import io.github.hichambenhsine.commonapi.enums.BeneficiaryType;

public class BeneficiaryCreatedEvent {
    private final String beneficiaryId;
    private final String nom;
    private final String prenom;
    private final String rib;
    private final BeneficiaryType type;

    public BeneficiaryCreatedEvent(String beneficiaryId, String nom, String prenom, String rib, BeneficiaryType type) {
        this.beneficiaryId = beneficiaryId;
        this.nom = nom;
        this.prenom = prenom;
        this.rib = rib;
        this.type = type;
    }

    public String getBeneficiaryId() { return beneficiaryId; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getRib() { return rib; }
    public BeneficiaryType getType() { return type; }
}
