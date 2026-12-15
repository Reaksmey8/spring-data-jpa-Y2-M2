package co.istad.springmvcy2.security;

// ប្រើ Role ពី model របស់ Project យើងផ្ទាល់ (មិនមែន org.apache.catalina.Role ទេ!)
import co.istad.springmvcy2.model.Role;
import co.istad.springmvcy2.model.User;
import co.istad.springmvcy2.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailsService {

    private final UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1. ទាញ User ពី Database តាម username; ប្រើ UsernameNotFoundException ដើម្បីឱ្យ Spring ឆ្លើយ 401 Unauthorized ពេលរកមិនឃើញ
        User foundUser = usersRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found: " + username));

        // 2. បំប្លែង Roles ពី List<Role> ទៅជា String[] (កាត់ "ROLE_" ចេញបើមាន ព្រោះ .roles(...) នឹងថែម "ROLE_" ឱ្យដោយស្វ័យប្រវត្តិ)
        String[] roleNames = foundUser.getRoles().stream()
                .map(Role::getName)
                .map(name -> name.startsWith("ROLE_") ? name.substring(5) : name)
                .toArray(String[]::new);

        // 3. បំប្លែង Entity User របស់យើង ទៅជា UserDetails របស់ Spring Security
        return org.springframework.security.core.userdetails.User.builder()
                .username(foundUser.getUsername())
                .password(foundUser.getEncryptedPassword())
                .disabled(!Boolean.TRUE.equals(foundUser.getIsActive())) // បិទការ Login បើ isActive == false
                .roles(roleNames)
                .build();
    }
}
