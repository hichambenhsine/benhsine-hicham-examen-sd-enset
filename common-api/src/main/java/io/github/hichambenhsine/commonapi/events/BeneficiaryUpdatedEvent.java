package io.github.hichambenhsine.commonapi.events;

public class BeneficiaryUpdatedEvent {
    private final String beneficiaryId;
    private final String nom;
    private final String prenom;
    private final String rib;

    public BeneficiaryUpdatedEvent(String beneficiaryId, String nom, String prenom, String rib) {
        this.beneficiaryId = beneficiaryId;
        this.nom = nom;
        this.prenom = prenom;
        this.rib = rib;
    }

    public String getBeneficiaryId() { return beneficiaryId; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getRib() { return rib; }
}
