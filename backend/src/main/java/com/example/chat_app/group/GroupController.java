package com.example.chat_app.group;

import com.example.chat_app.group.dto.CreateGroupDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {
    private final GroupService groupService;

    @PostMapping
    public ResponseEntity<?> creatGroup(@RequestBody CreateGroupDto createGroupDto) {
        return ResponseEntity.ok(groupService.createGroup(createGroupDto));
    }
}