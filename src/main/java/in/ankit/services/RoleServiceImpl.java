package in.ankit.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import in.ankit.models.Role;
import in.ankit.repositories.RoleRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
