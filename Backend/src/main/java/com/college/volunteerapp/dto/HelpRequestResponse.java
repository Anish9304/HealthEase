package com.college.volunteerapp.dto;

import com.college.volunteerapp.model.HelpRequest;
import com.college.volunteerapp.model.RequestStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HelpRequestResponse {

    private Long id;
    private String title;
    private String description;
    private String category;
    private RequestStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime acceptedAt;

    // Senior citizen info
    private Long seniorCitizenId;
    private String seniorCitizenName;
    private String seniorCitizenPhone;  // So volunteer can contact them

    // Volunteer info (only present when ACCEPTED)
    private Long volunteerId;
    private String volunteerName;
    private String volunteerPhone;   // Shown to senior citizen after acceptance
    private String volunteerAddress;

    public static HelpRequestResponse from(HelpRequest req) {
        HelpRequestResponse dto = new HelpRequestResponse();
        dto.setId(req.getId());
        dto.setTitle(req.getTitle());
        dto.setDescription(req.getDescription());
        dto.setCategory(req.getCategory());
        dto.setStatus(req.getStatus());
        dto.setCreatedAt(req.getCreatedAt());
        dto.setAcceptedAt(req.getAcceptedAt());

        // Senior citizen details
        if (req.getSeniorCitizen() != null) {
            dto.setSeniorCitizenId(req.getSeniorCitizen().getId());
            dto.setSeniorCitizenName(req.getSeniorCitizen().getName());
            dto.setSeniorCitizenPhone(req.getSeniorCitizen().getPhone());
        }

        // Volunteer details (only if accepted)
        if (req.getAcceptedByVolunteer() != null) {
            dto.setVolunteerId(req.getAcceptedByVolunteer().getId());
            dto.setVolunteerName(req.getAcceptedByVolunteer().getName());
            dto.setVolunteerPhone(req.getAcceptedByVolunteer().getPhone());
            dto.setVolunteerAddress(req.getAcceptedByVolunteer().getAddress());
        }

        return dto;
    }
}
