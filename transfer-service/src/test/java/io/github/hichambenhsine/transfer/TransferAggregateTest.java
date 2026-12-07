package io.github.hichambenhsine.transfer;

import org.axonframework.test.aggregate.AggregateTestFixture;
import org.axonframework.test.aggregate.FixtureConfiguration;
import io.github.hichambenhsine.commonapi.commands.CreateTransferCommand;
import io.github.hichambenhsine.commonapi.commands.UpdateTransferStatusCommand;
import io.github.hichambenhsine.commonapi.enums.TransferStatus;
import io.github.hichambenhsine.commonapi.enums.TransferType;
import io.github.hichambenhsine.commonapi.events.TransferCreatedEvent;
import io.github.hichambenhsine.commonapi.events.TransferStatusUpdatedEvent;
import io.github.hichambenhsine.transfer.command.aggregates.TransferAggregate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

class TransferAggregateTest {

    private FixtureConfiguration<TransferAggregate> fixture;
    private final Instant now = Instant.parse("2026-12-07T10:00:00Z");

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(TransferAggregate.class);
    }

    @Test
    void shouldCreateTransferWhenAmountAndBalanceAreValid() {
        fixture.givenNoPriorActivity()
                .when(new CreateTransferCommand("t-1", "b-1", "123456789012345678901234",
                        new BigDecimal("500"), "Test", now, TransferType.NORMAL))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new TransferCreatedEvent("t-1", "b-1", "123456789012345678901234",
                        new BigDecimal("500"), "Test", now, TransferType.NORMAL, TransferStatus.PENDING));
    }

    @Test
    void shouldRejectTransferWhenAmountIsTooLow() {
        fixture.givenNoPriorActivity()
                .when(new CreateTransferCommand("t-2", "b-1", "123456789012345678901234",
                        new BigDecimal("50"), "Petit montant", now, TransferType.NORMAL))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void shouldRejectTransferWhenBalanceIsInsufficient() {
        // RIB se terminant par un chiffre impair => solde insuffisant (regle POC)
        fixture.givenNoPriorActivity()
                .when(new CreateTransferCommand("t-3", "b-1", "123456789012345678901235",
                        new BigDecimal("500"), "Solde insuffisant", now, TransferType.NORMAL))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void shouldAllowTransitionFromPendingToExecuted() {
        fixture.given(new TransferCreatedEvent("t-4", "b-1", "123456789012345678901234",
                        new BigDecimal("500"), "Test", now, TransferType.NORMAL, TransferStatus.PENDING))
                .when(new UpdateTransferStatusCommand("t-4", TransferStatus.EXECUTED, "OK"))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new TransferStatusUpdatedEvent("t-4", TransferStatus.EXECUTED, "OK"));
    }

    @Test
    void shouldRejectInvalidTransition() {
        fixture.given(new TransferCreatedEvent("t-5", "b-1", "123456789012345678901234",
                        new BigDecimal("500"), "Test", now, TransferType.NORMAL, TransferStatus.PENDING),
                        new TransferStatusUpdatedEvent("t-5", TransferStatus.EXECUTED, "OK"))
                .when(new UpdateTransferStatusCommand("t-5", TransferStatus.CANCELED, "trop tard"))
                .expectException(IllegalStateException.class);
    }
}
