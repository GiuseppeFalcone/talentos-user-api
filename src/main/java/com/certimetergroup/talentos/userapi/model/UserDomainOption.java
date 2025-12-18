package com.certimetergroup.talentos.userapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Table(name = "user_domain_option")
@Builder
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class UserDomainOption {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ToString.Exclude
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "domain_id", nullable = false)
    private Long domainId;

    @Column(name = "domain_option_id", nullable = false)
    private Long domainOptionId;

    @Min(0) @Max(5)
    @Column(nullable = false)
    private int grade;
}

