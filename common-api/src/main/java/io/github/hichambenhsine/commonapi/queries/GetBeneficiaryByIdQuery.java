package io.github.hichambenhsine.commonapi.queries;

public class GetBeneficiaryByIdQuery {
    private final String beneficiaryId;
    public GetBeneficiaryByIdQuery(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getBeneficiaryId() { return beneficiaryId; }
}
