package io.github.hichambenhsine.commonapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class UpdateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private final String beneficiaryId;
    private final String nom;
    private final String prenom;
    private final String rib;

    public UpdateBeneficiaryCommand(String beneficiaryId, String nom, String prenom, String rib) {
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
