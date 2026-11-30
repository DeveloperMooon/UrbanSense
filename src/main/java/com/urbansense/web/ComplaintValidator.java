package com.urbansense.web;

import com.urbansense.model.Complaint;

import java.util.Set;

/** Validates and normalizes values received from complaint forms. */
final class ComplaintValidator {
    static final int MAX_TITLE_LENGTH = 120;
    static final int MAX_CATEGORY_LENGTH = 60;
    static final int MAX_LOCATION_LENGTH = 180;
    static final int MAX_DESCRIPTION_LENGTH = 4_000;

    static final Set<String> ALLOWED_CATEGORIES = Set.of(
            "Road Maintenance", "Waste Management", "Streetlight",
            "Water Supply", "Drainage", "Other");
    static final Set<String> ALLOWED_STATUSES = Set.of(
            "Pending", "In Progress", "Resolved");

    private ComplaintValidator() {
    }

    static Complaint newComplaint(String title, String category, String description, String location) {
        String normalizedTitle = required(title, "Complaint title", MAX_TITLE_LENGTH);
        String normalizedCategory = required(category, "Category", MAX_CATEGORY_LENGTH);
        String normalizedDescription = required(description, "Description", MAX_DESCRIPTION_LENGTH);
        String normalizedLocation = required(location, "Location", MAX_LOCATION_LENGTH);

        if (!ALLOWED_CATEGORIES.contains(normalizedCategory)) {
            throw new IllegalArgumentException("Invalid complaint category.");
        }
        return new Complaint(normalizedTitle, normalizedCategory, normalizedDescription, normalizedLocation);
    }

    static int complaintId(String value) {
        try {
            int id = Integer.parseInt(normalize(value));
            if (id > 0) {
                return id;
            }
        } catch (NumberFormatException ignored) {
            // The common error path is handled below with one safe client message.
        }
        throw new IllegalArgumentException("Invalid complaint ID.");
    }

    static String status(String value) {
        String normalizedStatus = normalize(value);
        if (!ALLOWED_STATUSES.contains(normalizedStatus)) {
            throw new IllegalArgumentException("Invalid complaint status.");
        }
        return normalizedStatus;
    }

    private static String required(String value, String fieldName, int maximumLength) {
        String normalizedValue = normalize(value);
        if (normalizedValue.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
        if (normalizedValue.length() > maximumLength) {
            throw new IllegalArgumentException(fieldName + " must be " + maximumLength + " characters or fewer.");
        }
        return normalizedValue;
    }

    private static String normalize(String value) {
        return value == null ? "" : value.strip();
    }
}
