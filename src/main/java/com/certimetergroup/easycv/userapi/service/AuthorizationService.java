package com.certimetergroup.easycv.userapi.service;

import com.certimetergroup.easycv.commons.enumeration.ResponseEnum;
import com.certimetergroup.easycv.commons.enumeration.UserRoleEnum;
import com.certimetergroup.easycv.commons.exception.FailureException;
import com.certimetergroup.easycv.userapi.context.RequestContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthorizationService {
    private final RequestContext requestContext;

    public void checkGetUsers() {
        if (Objects.equals(requestContext.getUserRole(), UserRoleEnum.EMPLOYEE))
            throw new FailureException(ResponseEnum.UNAUTHORIZED);
    }

    public void checkGetUser(Long requestedUserId) {
        switch (requestContext.getUserRole()) {
            case EMPLOYEE -> {
                boolean isAccessingSelf = requestContext.getUserId().equals(requestedUserId);
                boolean isAccessingManager = requestContext.getManagerId().equals(requestedUserId);

                if (!(isAccessingSelf || isAccessingManager))
                    throw new FailureException(ResponseEnum.UNAUTHORIZED);
            }
            case MANAGER -> {
                boolean isAccessingSelf = requestContext.getUserId().equals(requestedUserId);
                boolean isAccessingManager = requestContext.getManagerId() != null && requestContext.getManagerId().equals(requestedUserId);
                boolean isAccessingEmployee = requestContext.getEmployeeIds().contains(requestedUserId);

                if (!(isAccessingSelf || isAccessingManager || isAccessingEmployee))
                    throw new FailureException(ResponseEnum.UNAUTHORIZED);
            }
            default -> {}
        }
    }

    public void checkPostAndDelete() {
        if (requestContext.getUserRole().equals(UserRoleEnum.MANAGER) ||
                requestContext.getUserRole().equals( UserRoleEnum.EMPLOYEE))
            throw new FailureException(ResponseEnum.UNAUTHORIZED);
    }

    public void checkPutAndPatch(Long requestedUserId) {
        switch (requestContext.getUserRole()) {
            case EMPLOYEE, MANAGER -> {
                boolean isAccessingSelf = requestContext.getUserId().equals(requestedUserId);

                if (!isAccessingSelf)
                    throw new FailureException(ResponseEnum.UNAUTHORIZED);
            }
            default -> {}
        }
    }
}
