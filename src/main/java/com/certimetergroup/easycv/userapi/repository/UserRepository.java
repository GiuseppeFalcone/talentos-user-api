package com.certimetergroup.easycv.userapi.repository;

import com.certimetergroup.easycv.userapi.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findAllByUsernameContainingIgnoreCase(Pageable pageable, String username);

    Page<User> findAllByRoleIgnoreCase(Pageable paging, String queryRole);

    Page<User> findAllByRoleIgnoreCaseAndUsernameContainingIgnoreCase(Pageable paging, String role, String username);
}
