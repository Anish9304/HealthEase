package com.college.volunteerapp.controller;

import com.college.volunteerapp.dto.ApiResponse;
import com.college.volunteerapp.dto.HelpRequestDTO;
import com.college.volunteerapp.dto.HelpRequestResponse;
import com.college.volunteerapp.service.HelpRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class HelpRequestController {

    private final HelpRequestService helpRequestService;

    // ─────────────────────────────────────────────────────────────
    // SENIOR CITIZEN: Create a new help request
    // POST /api/requests
    // ─────────────────────────────────────────────────────────────
    @PostMapping("new/request")
    public ResponseEntity<ApiResponse<HelpRequestResponse>> createRequest(
            @Valid @RequestBody HelpRequestDTO dto) {

        HelpRequestResponse response = helpRequestService.createRequest(dto);
        return ResponseEntity.ok(ApiResponse.success("Help request posted successfully", response));
    }

    // ─────────────────────────────────────────────────────────────
    // VOLUNTEER: Get all OPEN requests
    // GET /api/requests/open
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/open/requests")
    public ResponseEntity<ApiResponse<List<HelpRequestResponse>>> getAllOpenRequests() {

        List<HelpRequestResponse> requests = helpRequestService.getAllOpenRequests();
        return ResponseEntity.ok(ApiResponse.success("Open requests fetched", requests));
    }

    // ─────────────────────────────────────────────────────────────
    // VOLUNTEER: Accept a request
    // PUT /api/requests/{requestId}/accept?volunteerId=5
    // ─────────────────────────────────────────────────────────────
    @PutMapping("/{requestId}/accept")
    public ResponseEntity<ApiResponse<HelpRequestResponse>> acceptRequest(
            @PathVariable Long requestId,
            @RequestParam Long volunteerId) {

        HelpRequestResponse response =
                helpRequestService.acceptRequest(requestId, volunteerId);

        return ResponseEntity.ok(ApiResponse.success("Request accepted successfully", response));
    }

    // ─────────────────────────────────────────────────────────────
    // SENIOR CITIZEN: Get all their requests
    // GET /api/requests/senior/{seniorCitizenId}
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/senior/{seniorCitizenId}")
    public ResponseEntity<ApiResponse<List<HelpRequestResponse>>> getRequestsBySeniorCitizen(
            @PathVariable Long seniorCitizenId) {

        List<HelpRequestResponse> requests =
                helpRequestService.getRequestsBySeniorCitizen(seniorCitizenId);

        return ResponseEntity.ok(ApiResponse.success("Senior citizen requests fetched", requests));
    }

    // ─────────────────────────────────────────────────────────────
    // VOLUNTEER: Get accepted requests
    // GET /api/requests/volunteer/{volunteerId}/accepted
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/volunteer/{volunteerId}/accepted")
    public ResponseEntity<ApiResponse<List<HelpRequestResponse>>> getAcceptedByVolunteer(
            @PathVariable Long volunteerId) {

        List<HelpRequestResponse> requests =
                helpRequestService.getAcceptedRequestsByVolunteer(volunteerId);

        return ResponseEntity.ok(ApiResponse.success("Volunteer accepted requests fetched", requests));
    }

    // ─────────────────────────────────────────────────────────────
    // Get request by ID
    // GET /api/requests/{requestId}
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/{requestId}")
    public ResponseEntity<ApiResponse<HelpRequestResponse>> getRequestById(
            @PathVariable Long requestId) {

        HelpRequestResponse response =
                helpRequestService.getRequestById(requestId);

        return ResponseEntity.ok(ApiResponse.success("Request fetched", response));
    }

    // ─────────────────────────────────────────────────────────────
    // SENIOR CITIZEN: Delete their request
    // DELETE /api/requests/{requestId}?seniorCitizenId=3
    // ─────────────────────────────────────────────────────────────
    @DeleteMapping("/{requestId}")
    public ResponseEntity<ApiResponse<Void>> deleteRequest(
            @PathVariable Long requestId,
            @RequestParam Long seniorCitizenId) {

        helpRequestService.deleteRequest(requestId, seniorCitizenId);

        return ResponseEntity.ok(ApiResponse.success("Request deleted successfully", null));
    }
}