package Splitwise.impl.Backend.service;

import Splitwise.impl.Backend.dto.GroupRequest;
import Splitwise.impl.Backend.dto.UpdateGroupMembersRequest;
import Splitwise.impl.Backend.entity.Group;
import Splitwise.impl.Backend.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;

    public Group createGroup(GroupRequest request) {
        Group group = Group.builder()
                .name(request.getName())
                .memberIds(request.getMemberIds())
                .build();
        return groupRepository.save(group);
    }

    public Group addMembers(String groupId, UpdateGroupMembersRequest request) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        var members = new HashSet<>(group.getMemberIds());
        members.addAll(request.getMemberIds());
        group.setMemberIds(members.stream().toList());

        return groupRepository.save(group);
    }

    public Group removeMembers(String groupId, UpdateGroupMembersRequest request) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        var members = new HashSet<>(group.getMemberIds());
        request.getMemberIds().forEach(members::remove);
        group.setMemberIds(members.stream().toList());

        return groupRepository.save(group);
    }

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public void deleteGroup(String groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found with id: " + groupId));
        groupRepository.delete(group);
    }
}

