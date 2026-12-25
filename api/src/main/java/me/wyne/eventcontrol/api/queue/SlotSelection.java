package me.wyne.eventcontrol.api.queue;

import me.wyne.eventcontrol.api.event.EventDefinition;
import me.wyne.eventcontrol.api.event.PreparedEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/**
 * The outcome of a {@link QueueSource} choosing what fills a slot.
 *
 * <p>A simple source returns only a definition via {@link #of(EventDefinition)}.
 * A source that prepares candidates during selection — such as a player poll —
 * can hand over the winning {@link PreparedEvent} (or its in-flight future) so
 * the engine keeps it alive instead of preparing the event a second time.
 */
public final class SlotSelection {

    private final EventDefinition definition;
    private final @Nullable CompletableFuture<PreparedEvent> preparation;
    private final @Nullable Runnable cancelPreparation;

    private SlotSelection(
            @NotNull EventDefinition definition,
            @Nullable CompletableFuture<PreparedEvent> preparation,
            @Nullable Runnable cancelPreparation
    ) {
        this.definition = Objects.requireNonNull(definition, "definition");
        this.preparation = preparation;
        this.cancelPreparation = cancelPreparation;
    }

    public static @NotNull SlotSelection of(@NotNull EventDefinition definition) {
        return new SlotSelection(definition, null, null);
    }

    public static @NotNull SlotSelection prepared(@NotNull PreparedEvent prepared) {
        Objects.requireNonNull(prepared, "prepared");
        return new SlotSelection(
                prepared.getDefinition(),
                CompletableFuture.completedFuture(prepared),
                null
        );
    }

    public static @NotNull SlotSelection preparing(
            @NotNull EventDefinition definition,
            @NotNull CompletableFuture<PreparedEvent> preparation,
            @Nullable Runnable cancelPreparation
    ) {
        return new SlotSelection(
                definition,
                Objects.requireNonNull(preparation, "preparation"),
                cancelPreparation
        );
    }

    public @NotNull EventDefinition getDefinition() {
        return definition;
    }

    /** Non-null when the source already started or completed preparation for this selection. */
    public @Nullable CompletableFuture<PreparedEvent> getPreparation() {
        return preparation;
    }

    /** Optional hook invoked if the slot is cancelled while {@link #getPreparation()} is still in flight. */
    public @Nullable Runnable getCancelPreparation() {
        return cancelPreparation;
    }

}
