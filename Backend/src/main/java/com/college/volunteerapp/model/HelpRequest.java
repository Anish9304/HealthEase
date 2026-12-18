package com.college.volunteerapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "help_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HelpRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The senior citizen who posted this request
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "senior_citizen_id", nullable = false)
    private User seniorCitizen;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    // e.g. "Grocery Shopping", "Medical Appointment", "Home Repair"
    private String category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;  // OPEN, ACCEPTED

    // The volunteer who accepted — null when OPEN
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "accepted_by_volunteer_id")
    private User acceptedByVolunteer;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime acceptedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.status = RequestStatus.OPEN;
    }
}
