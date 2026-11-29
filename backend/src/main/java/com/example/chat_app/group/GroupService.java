package com.example.chat_app.group;

import com.example.chat_app.group.dto.CreateGroupDto;
import com.example.chat_app.group.dto.GroupResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;

    @Transactional
    public GroupResponseDto createGroup(CreateGroupDto createGroupDto) {
        System.out.println(createGroupDto.createdBy() + "---" + createGroupDto.name());
        Group ng = Group.builder()
                .createdBy(createGroupDto.createdBy())
                .name(createGroupDto.name())
                .build();
        Group g = groupRepository.save(ng);
        System.out.println("Gid" + g.getGroupId());
        return new GroupResponseDto(
                g.getGroupId(),
                g.getName(),
                g.getCreatedAt(),
                g.getCreatedBy()
        );
    }
}