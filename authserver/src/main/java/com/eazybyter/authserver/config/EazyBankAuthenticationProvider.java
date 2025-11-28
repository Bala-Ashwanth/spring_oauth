package com.eazybyter.authserver.config;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class EazyBankAuthenticationProvider implements AuthenticationProvider {

    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    public EazyBankAuthenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        UserDetails userDetails = userDetailsService.loadUserByUsername(authentication.getName());
//        if (passwordEncoder.matches(authentication.getCredentials().toString(), userDetails.getPassword())) {
        return new UsernamePasswordAuthenticationToken(authentication.getPrincipal(), authentication.getCredentials(), userDetails.getAuthorities());
//        } else {
//            throw new BadCredentialsException("Invalid Password");
//        }

    }

    @Override
    public boolean supports(Class<?> authentication) {
        return (UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication));
    }
    public static void main(String[] args) {
        // flat map
//        List<List<String>> sampleList = Arrays.asList(Arrays.asList("1", "2", "3", "4", "5", "6"), Arrays.asList("1", "2", "3", "4", "5", "6"));
//        System.out.println(sampleList.stream().flatMap(List::stream).collect(Collectors.toUnmodifiableList()));

//        List<String> names = Arrays.asList("Alice", "Bob", "Alice", "David", "Bob");
//        names.stream()
//                .distinct()
//                .forEach(System.out::println);
//        Objects.hash("s", null)
        List<Employee> employees = Arrays.asList(new Employee(21, 2, "random"), new Employee(22, 8, "itachi")
                , new Employee(27, 4, "polar"));
        Map<Integer, List<Employee>> listMap = employees.stream().sorted(Comparator.comparing(Employee::getExperience).reversed()
                        .thenComparing((Employee::getAge)).thenComparing(Employee::getName))
                .collect(Collectors.groupingBy((employee) -> employee.getName().length()));

//        print(List.of("1", "2", "3"));
    }

//    private static <T extends Strinsssssdg> void print(List<T> printThese) {
//        System.out.println(printThese);
}


