package com.certimetergroup.easycv.userapi.repository.specification;

import com.certimetergroup.easycv.commons.enumeration.UserRoleEnum;
import com.certimetergroup.easycv.userapi.model.User;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.Set;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserSpecification {

    public static Specification<User> containsUsername(String username) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(username)) {
                return cb.conjunction();
            }
            return cb.like(cb.lower(root.get("username")), "%" + username.toLowerCase() + "%");
        };
    }

    public static Specification<User> hasUsername(String username) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(username)) {
                return cb.conjunction();
            }
            return cb.equal(cb.lower(root.get("username")), username.toLowerCase());
        };
    }

    public static Specification<User> hasRole(UserRoleEnum role) {
        return (root, query, cb) -> {
            if (role == null) {
                return cb.conjunction();
            }
            return cb.equal(root.get("role"), role);
        };
    }

    public static Specification<User> idIn(Set<Long> ids) {
        return (root, query, cb) -> {
            if (CollectionUtils.isEmpty(ids)) {
                return cb.disjunction();
            }
            return root.get("id").in(ids);
        };
    }
}
