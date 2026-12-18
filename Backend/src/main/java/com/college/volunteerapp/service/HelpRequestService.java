package com.college.volunteerapp.service;

import com.college.volunteerapp.dto.HelpRequestDTO;
import com.college.volunteerapp.dto.HelpRequestResponse;
import com.college.volunteerapp.model.HelpRequest;
import com.college.volunteerapp.model.RequestStatus;
import com.college.volunteerapp.model.User;
import com.college.volunteerapp.model.UserRole;
import com.college.volunteerapp.repository.HelpRequestRepository;
import com.college.volunteerapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HelpRequestService {

    private final HelpRequestRepository helpRequestRepository;
    private final UserRepository userRepository;

    // ─────────────────────────────────────────────────────────────
    // SENIOR CITIZEN: Post a new help request
    // ─────────────────────────────────────────────────────────────
    public HelpRequestResponse createRequest(HelpRequestDTO dto) {
        User seniorCitizen = userRepository.findById(dto.getSeniorCitizenId())
                .orElseThrow(() -> new RuntimeException("Senior citizen not found with id: " + dto.getSeniorCitizenId()));

        if (seniorCitizen.getRole() != UserRole.SENIOR_CITIZEN) {
            throw new RuntimeException("Only senior citizens can post help requests");
        }

        HelpRequest request = HelpRequest.builder()
                .seniorCitizen(seniorCitizen)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .status(RequestStatus.OPEN)
                .build();

        return HelpRequestResponse.from(helpRequestRepository.save(request));
    }

    // ─────────────────────────────────────────────────────────────
    // VOLUNTEER: Get all OPEN requests (volunteer main page)
    // ─────────────────────────────────────────────────────────────
    public List<HelpRequestResponse> getAllOpenRequests() {
        return helpRequestRepository.findAllByStatus(RequestStatus.OPEN)
                .stream()
                .map(HelpRequestResponse::from)
                .collect(Collectors.toList());
    }

    // ─────────────────────────────────────────────────────────────
    // VOLUNTEER: Accept a request
    //   - Changes status to ACCEPTED
    //   - Assigns volunteer
    //   - Removes from the open list automatically (status != OPEN)
    // ─────────────────────────────────────────────────────────────
    @Transactional
    public HelpRequestResponse acceptRequest(Long requestId, Long volunteerId) {
        HelpRequest request = helpRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Help request not found with id: " + requestId));

        if (request.getStatus() == RequestStatus.ACCEPTED) {
            throw new RuntimeException("This request has already been accepted by another volunteer");
        }

        User volunteer = userRepository.findById(volunteerId)
                .orElseThrow(() -> new RuntimeException("Volunteer not found with id: " + volunteerId));

        if (volunteer.getRole() != UserRole.VOLUNTEER) {
            throw new RuntimeException("Only volunteers can accept requests");
        }

        request.setStatus(RequestStatus.ACCEPTED);
        request.setAcceptedByVolunteer(volunteer);
        request.setAcceptedAt(LocalDateTime.now());

        return HelpRequestResponse.from(helpRequestRepository.save(request));
    }

    // ─────────────────────────────────────────────────────────────
    // SENIOR CITIZEN: View ALL their requests (open + accepted)
    // ─────────────────────────────────────────────────────────────
    public List<HelpRequestResponse> getRequestsBySeniorCitizen(Long seniorCitizenId) {
        User seniorCitizen = userRepository.findById(seniorCitizenId)
                .orElseThrow(() -> new RuntimeException("Senior citizen not found with id: " + seniorCitizenId));

        return helpRequestRepository.findAllBySeniorCitizen(seniorCitizen)
                .stream()
                .map(HelpRequestResponse::from)
                .collect(Collectors.toList());
    }

    // ─────────────────────────────────────────────────────────────
    // VOLUNTEER: View all requests they have accepted
    // ─────────────────────────────────────────────────────────────
    public List<HelpRequestResponse> getAcceptedRequestsByVolunteer(Long volunteerId) {
        User volunteer = userRepository.findById(volunteerId)
                .orElseThrow(() -> new RuntimeException("Volunteer not found with id: " + volunteerId));

        return helpRequestRepository.findAllByAcceptedByVolunteer(volunteer)
                .stream()
                .map(HelpRequestResponse::from)
                .collect(Collectors.toList());
    }

    // ─────────────────────────────────────────────────────────────
    // SENIOR CITIZEN: Delete / cancel a request (only if still OPEN)
    // ─────────────────────────────────────────────────────────────
    public void deleteRequest(Long requestId, Long seniorCitizenId) {
        HelpRequest request = helpRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Help request not found with id: " + requestId));

        if (!request.getSeniorCitizen().getId().equals(seniorCitizenId)) {
            throw new RuntimeException("You can only delete your own requests");
        }

        if (request.getStatus() == RequestStatus.ACCEPTED) {
            throw new RuntimeException("Cannot delete a request that has already been accepted");
        }

        helpRequestRepository.delete(request);
    }

    // ─────────────────────────────────────────────────────────────
    // Get single request by ID (useful for detail view)
    // ─────────────────────────────────────────────────────────────
    public HelpRequestResponse getRequestById(Long requestId) {
        HelpRequest request = helpRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Help request not found with id: " + requestId));
        return HelpRequestResponse.from(request);
    }
}
