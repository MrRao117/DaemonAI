package com.tushar.projects.DaemonAI.mapper;

import com.tushar.projects.DaemonAI.dto.member.MemberResponse;
import com.tushar.projects.DaemonAI.entity.ProjectMember;
import com.tushar.projects.DaemonAI.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import javax.xml.stream.events.StartElement;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {

    @Mapping(target = "userId", source = "id")
    @Mapping(target = "projectRole", constant = "OWNER")
    MemberResponse toProjectMemberResponseFromOwner(User owner);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "name", source = "user.name")
    MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember);
}
