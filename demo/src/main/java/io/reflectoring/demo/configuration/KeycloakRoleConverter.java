package io.reflectoring.demo.configuration;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class KeycloakRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
//    for key
/*    @Override
    public Collection<GrantedAuthority> convert(Jwt source) {
        Map<String, Object> realmAccess = (Map<String, Object>) source.getClaims().get("realm_access");
        if (realmAccess == null || realmAccess.isEmpty()) {
            return List.of();
        }
        List<GrantedAuthority> grantedAuthorities = ((List<String>) realmAccess.get("roles")).stream()
                .map(roleName -> "ROLE_".concat(roleName)).map(SimpleGrantedAuthority::new)
                .collect(Collectors.toUnmodifiableList());
        return grantedAuthorities;
    }*/

    @Override
    public Collection<GrantedAuthority> convert(Jwt source) {
        List<String> scopes = (List<String>) source.getClaims().get("roles");
        if (scopes == null || scopes.isEmpty()) {
            return List.of();
        }
        List<GrantedAuthority> grantedAuthorities = scopes.stream()
                .map(roleName -> "ROLE_".concat(roleName)).map(SimpleGrantedAuthority::new)
                .collect(Collectors.toUnmodifiableList());
        return grantedAuthorities;
    }
}
