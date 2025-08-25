package Splitwise.impl.Backend.controller;

import Splitwise.impl.Backend.dto.GroupRequest;
import Splitwise.impl.Backend.dto.UpdateGroupMembersRequest;
import Splitwise.impl.Backend.entity.Group;
import Splitwise.impl.Backend.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping("/create-group")
    public ResponseEntity<Group> createGroup(@Valid @RequestBody GroupRequest request) {
        return ResponseEntity.ok(groupService.createGroup(request));
    }

    @PostMapping("/{groupId}/members")
    public ResponseEntity<Group> addMembers(@PathVariable String groupId,
                                            @RequestBody UpdateGroupMembersRequest request) {
        return ResponseEntity.ok(groupService.addMembers(groupId, request));
    }

    @DeleteMapping("/{groupId}/members")
    public ResponseEntity<Group> removeMembers(@PathVariable String groupId,
                                               @RequestBody UpdateGroupMembersRequest request) {
        return ResponseEntity.ok(groupService.removeMembers(groupId, request));
    }

    @DeleteMapping("/delete/{groupId}")
    public ResponseEntity<String> deleteGroup(@PathVariable String groupId) {
        groupService.deleteGroup(groupId);
        return ResponseEntity.ok("Group deleted successfully");
    }

    /**
     * Get all groups
     * @return
     */
    @GetMapping
    public ResponseEntity<List<Group>> getGroups() {
        return ResponseEntity.ok(groupService.getAllGroups());
    }
}
