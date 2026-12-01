package nl.lunatech.porto.api.dto;

/**
 * {@code undo=true} restores a cancelled session; omitted or false cancels it.
 * <p>
 * {@code undo} is a {@link Boolean} rather than a primitive: Jackson 3 (Quarkus 4) enables
 * {@code FAIL_ON_NULL_FOR_PRIMITIVES} by default, so an omitted primitive would be a 400.
 */
public record CancelSessionRequest(String reason, Boolean undo) {
    public CancelSessionRequest {
        if (undo == null) {
            undo = Boolean.FALSE;
        }
    }
}
