package com.example.demo.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;

/**
 * Downstream services (account-service, customer-service, transaction-service) return
 * JSON error bodies shaped like {"message": "..."} when a call fails. A raw
 * FeignException#getMessage() dumps the whole HTTP call (method, URL, status, body),
 * which is not something to show a user. This pulls out just the clean message.
 */
public final class ErrorMessageExtractor {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ErrorMessageExtractor() {
    }

    public static String extract(Exception e) {
        if (e instanceof FeignException feignException) {
            String body = feignException.contentUTF8();
            if (body != null && !body.isBlank()) {
                try {
                    JsonNode node = MAPPER.readTree(body);
                    if (node.has("message") && !node.get("message").isNull()) {
                        return node.get("message").asText();
                    }
                } catch (Exception parseError) {
                    // body wasn't the expected shape — fall through to a generic message
                }
            }
            return switch (feignException.status()) {
                case 404 -> "The requested record could not be found.";
                case 400 -> "The request was invalid. Please check the details you entered.";
                case 409 -> "This action conflicts with the current state of the record.";
                case 500, 502, 503 -> "The service is temporarily unavailable. Please try again shortly.";
                default -> "Something went wrong (status " + feignException.status() + "). Please try again.";
            };
        }
        return "Something went wrong. Please try again.";
    }
}
