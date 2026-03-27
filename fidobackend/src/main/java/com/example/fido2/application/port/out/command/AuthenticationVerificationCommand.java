package com.example.fido2.application.port.out.command;

/**
 * Command object carrying the raw authentication ceremony data to the FIDO2 validation port.
 * All binary fields are base64url-encoded strings as received from the browser.
 */
public record AuthenticationVerificationCommand(
        /** base64url-encoded credential ID from the assertion. */
        String credentialId,

        /** base64url-encoded authenticatorData from the assertion response. */
        String authenticatorData,

        /** base64url-encoded clientDataJSON from the assertion response. */
        String clientDataJSON,

        /** base64url-encoded signature from the assertion response. */
        String signature,

        /** base64url-encoded userHandle (may be null for non-resident keys). */
        String userHandle,

        /** Optional client extension JSON (may be null). */
        String clientExtensionsJSON,

        /** Raw challenge bytes stored at session initiation. */
        byte[] challengeBytes,

        /** CBOR-serialised AttestedCredentialData retrieved from the credential store. */
        byte[] storedAttestedCredentialDataBytes,

        /** Sign count stored for this credential — used for cloning detection. */
        long storedSignCount,

        /** Full origin as configured in FidoProperties. */
        String rpOrigin,

        /** Relying Party ID. */
        String rpId
) {}
