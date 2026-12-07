package io.github.hichambenhsine.beneficiary;

import org.axonframework.test.aggregate.AggregateTestFixture;
import org.axonframework.test.aggregate.FixtureConfiguration;
import io.github.hichambenhsine.beneficiary.command.aggregates.BeneficiaryAggregate;
import io.github.hichambenhsine.commonapi.commands.CreateBeneficiaryCommand;
import io.github.hichambenhsine.commonapi.enums.BeneficiaryType;
import io.github.hichambenhsine.commonapi.events.BeneficiaryCreatedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BeneficiaryAggregateTest {

    private FixtureConfiguration<BeneficiaryAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(BeneficiaryAggregate.class);
    }

    @Test
    void shouldCreateBeneficiaryWhenRibIsValid() {
        String id = "b-1";
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand(id, "Dupont", "Jean", "123456789012345678901234", BeneficiaryType.PHYSIQUE))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new BeneficiaryCreatedEvent(id, "Dupont", "Jean", "123456789012345678901234", BeneficiaryType.PHYSIQUE));
    }

    @Test
    void shouldRejectBeneficiaryWhenRibIsInvalid() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b-2", "Societe", "X", "12345", BeneficiaryType.MORALE))
                .expectException(IllegalArgumentException.class);
    }
}
