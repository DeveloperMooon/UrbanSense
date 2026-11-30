package com.urbansense.web;

import com.urbansense.model.Complaint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ComplaintValidatorTest {
    @Test
    void newComplaintNormalizesValidValues() {
        Complaint complaint = ComplaintValidator.newComplaint(
                "  Broken streetlight  ", "Streetlight", "  Pole is dark after sunset.  ", "  Main Road  ");

        assertEquals("Broken streetlight", complaint.getTitle());
        assertEquals("Streetlight", complaint.getCategory());
        assertEquals("Pole is dark after sunset.", complaint.getDescription());
        assertEquals("Main Road", complaint.getLocation());
        assertEquals("Pending", complaint.getStatus());
    }

    @Test
    void newComplaintRejectsMissingOrForgedCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> ComplaintValidator.newComplaint("Title", "", "Description", "Location"));
        assertThrows(IllegalArgumentException.class,
                () -> ComplaintValidator.newComplaint("Title", "Forged", "Description", "Location"));
    }

    @Test
    void statusAndIdAcceptOnlyValidValues() {
        assertEquals(7, ComplaintValidator.complaintId(" 7 "));
        assertEquals("In Progress", ComplaintValidator.status(" In Progress "));
        assertThrows(IllegalArgumentException.class, () -> ComplaintValidator.complaintId("0"));
        assertThrows(IllegalArgumentException.class, () -> ComplaintValidator.status("Deleted"));
    }
}
