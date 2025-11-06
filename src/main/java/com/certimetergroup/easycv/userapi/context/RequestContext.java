package com.certimetergroup.easycv.userapi.context;

import com.certimetergroup.easycv.commons.enumeration.UserRoleEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Set;

@Component
@RequestScope
@Data
@NoArgsConstructor
public class RequestContext {
    private Long userId;
    private UserRoleEnum userRole;
    private Long managerId;
    private Set<Long> employeeIds;
    private String accessToken;
}
