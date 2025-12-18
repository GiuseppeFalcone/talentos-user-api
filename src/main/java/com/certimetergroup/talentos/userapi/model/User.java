package com.certimetergroup.talentos.userapi.model;

import com.certimetergroup.talentos.commons.enumeration.UserRoleEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "user")
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "Username cannot be blank")
    @Column(name = "username", nullable = false, unique = true, length = 64)
    @EqualsAndHashCode.Include
    private String username;

    @NotBlank(message = "Password required")
    @Column(name = "password_hash", nullable = false, length = 128)
    @ToString.Exclude
    private String passwordHash;

    @NotBlank(message = "Name cannot be blank")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "lastName cannot be blank")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "refresh_token", length = 1024)
    private String refreshToken;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRoleEnum role;

    @Email(message = "Email is not valid")
    private String email;

    @ToString.Exclude
    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinTable(
            name = "employee_manager",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "manager_id")
    )
    private User manager;

    @ToString.Exclude
    @Builder.Default
    @OneToMany(mappedBy = "manager", fetch = FetchType.LAZY, cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    private Set<User> employees = new HashSet<>();

    @Builder.Default
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserDomainOption> userDomainOptions = new HashSet<>();

    public void setManager(User manager) {
        if (this.equals(manager))
            throw new IllegalArgumentException("User cannot be its own manager");
        manager.getEmployees().add(this);
        this.manager = manager;
    }

    public void addEmployee(User employee) {
        employee.setManager(this);
        this.employees.add(employee);
    }

    public void removeEmployee(User employee) {
        this.employees.remove(employee);
    }

    public void addDomainOption(UserDomainOption userDomainOption) {
        userDomainOption.setUser(this);
        this.userDomainOptions.add(userDomainOption);
    }

    public void removeDomainOption(UserDomainOption userDomainOption) {
        this.userDomainOptions.remove(userDomainOption);
        userDomainOption.setUser(null);
    }
}
