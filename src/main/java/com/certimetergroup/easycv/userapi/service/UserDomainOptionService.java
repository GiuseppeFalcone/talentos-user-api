package com.certimetergroup.easycv.userapi.service;

import com.certimetergroup.easycv.userapi.repository.UserDomainOptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDomainOptionService {
    private final UserDomainOptionRepository userDomOptRepository;
}
