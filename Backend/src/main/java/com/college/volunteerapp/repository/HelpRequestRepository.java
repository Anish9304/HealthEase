package com.college.volunteerapp.repository;

import com.college.volunteerapp.model.HelpRequest;
import com.college.volunteerapp.model.RequestStatus;
import com.college.volunteerapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HelpRequestRepository extends JpaRepository<HelpRequest, Long> {

    // All OPEN requests — shown on volunteer main page
    List<HelpRequest> findAllByStatus(RequestStatus status);

    // All requests posted by a specific senior citizen
    List<HelpRequest> findAllBySeniorCitizen(User seniorCitizen);

    // All requests accepted by a specific volunteer
    List<HelpRequest> findAllByAcceptedByVolunteer(User volunteer);

    // Requests posted by senior citizen with a specific status
    List<HelpRequest> findAllBySeniorCitizenAndStatus(User seniorCitizen, RequestStatus status);
}
