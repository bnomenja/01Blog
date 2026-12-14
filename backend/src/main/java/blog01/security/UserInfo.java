package blog01.security;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import blog01.entity.Role;
import blog01.entity.User;

public class UserInfo implements UserDetails, CredentialsContainer {
    private Long id;
    private String email;
    private String pseudo;
    private String password;
    private Role role;
    private boolean banned = false;

    public UserInfo(User user){
        this.id = user.getId();
        this.email = user.getEmail();
        this.pseudo = user.getUsername();
        this.password = user.getPassword();
        this.role = user.getRole();
        this.banned = user.isBanned();
    }

    public Long getId(){return this.id;}
    public String getPseudo(){return this.pseudo;}
    
    @Override
    public String getUsername(){return this.email;}

    @Override
    public void eraseCredentials() {this.password = null;}

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_"+role.name()));
    }

    @Override
    public @Nullable String getPassword() {return this.password;}

    @Override public boolean isAccountNonLocked() { return !banned; }
    
}
