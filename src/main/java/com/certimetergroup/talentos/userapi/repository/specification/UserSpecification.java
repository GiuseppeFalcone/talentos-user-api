package com.certimetergroup.talentos.userapi.repository.specification;

import com.certimetergroup.talentos.commons.enumeration.UserRoleEnum;
import com.certimetergroup.talentos.userapi.model.User;
import com.certimetergroup.talentos.userapi.model.UserDomainOption;
import jakarta.persistence.criteria.Join;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.Set;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserSpecification {

    public static Specification<User> search(String text) {
        return (root, query, cb) -> {

            if (!StringUtils.hasText(text))
                return cb.conjunction();

            String pattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("username")), pattern),
                    cb.like(cb.lower(root.get("firstName")), pattern),
                    cb.like(cb.lower(root.get("lastName")), pattern)
            );
        };
    }

    public static Specification<User> hasRole(UserRoleEnum role) {
        return (root, query, cb) -> {

            if (role == null)
                return cb.conjunction();

            return cb.equal(root.get("role"), role);
        };
    }

    public static Specification<User> idIn(Set<Long> ids) {
        return (root, query, cb) -> {

            if (CollectionUtils.isEmpty(ids))
                return cb.disjunction();

            return root.get("id").in(ids);
        };
    }

    public static Specification<User> hasDomainOptions(Set<Long> domainOptionIds) {
        return (root, query, cb) -> {

            if (CollectionUtils.isEmpty(domainOptionIds))
                return cb.conjunction();

            if (query != null)
                query.distinct(true);

            Join<User, UserDomainOption> join = root.join("userDomainOptions");

            return join.get("domainOptionId").in(domainOptionIds);
        };
    }

    public static Specification<User> usernameEquals(String username) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(username))
                return cb.conjunction();

            return cb.equal(root.get("username"), username);
        };
    }
}
