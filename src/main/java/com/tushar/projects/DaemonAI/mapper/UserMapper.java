package com.tushar.projects.DaemonAI.mapper;

import com.tushar.projects.DaemonAI.dto.auth.SignupRequest;
import com.tushar.projects.DaemonAI.dto.auth.UserProfileResponse;
import com.tushar.projects.DaemonAI.entity.User;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);

    UserProfileResponse toUserProfileResponse(User user);

}
