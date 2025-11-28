package io.reflectoring.demo.controller;

import io.reflectoring.demo.model.Customer;
import io.reflectoring.demo.repository.CustomerRepository;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Date;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
//    private final AuthenticationManager authenticationManager;
    private final Environment environment;

    public UserController(CustomerRepository customerRepository, PasswordEncoder passwordEncoder/*, AuthenticationManager authenticationManager*/, Environment environment) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
//        this.authenticationManager = authenticationManager;
        this.environment = environment;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Customer customer) {
        try {
            String hashPwd = passwordEncoder.encode(customer.getPwd());
            customer.setPwd(hashPwd);
            customer.setCreateDt(new Date(System.currentTimeMillis()));
            Customer savedCustomer = customerRepository.save(customer);

            if (savedCustomer.getId() > 0) {
                return ResponseEntity.status(HttpStatus.CREATED).
                        body("Given user details are successfully registered");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                        body("User registration failed");
            }
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).
                    body("An exception occurred: " + ex.getMessage());
        }
    }

    @RequestMapping("/user")
    public Customer getUserDetailsAfterLogin(Authentication authentication) {
        Optional<Customer> optionalCustomer = customerRepository.findByEmail(authentication.getName());
        return optionalCustomer.orElse(null);
    }

    /*@PostMapping("/login")
    public ResponseEntity login(@RequestBody LoginRequestDto loginRequestDto) {
        String jwt = null;
        UsernamePasswordAuthenticationToken unAuthenticated = UsernamePasswordAuthenticationToken.unauthenticated(loginRequestDto.username(), loginRequestDto.password());
        Authentication authenticate = authenticationManager.authenticate(unAuthenticated);
        if (null != authenticate && authenticate.isAuthenticated()) {
            String jwtSecret = environment.getProperty("JWT_SECRET", "thisisasecretkeythatislongenoughforhs256algorithm");
            SecretKey secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            jwt = Jwts.builder().issuer("Easy Bank").subject("JWT token")
                    .claim("username", authenticate.getName())
                    .claim("authorities", authenticate.getAuthorities().stream().map(GrantedAuthority::getAuthority)
                            .collect(Collectors.joining()))
                    .issuedAt(new java.util.Date())
                    .expiration(new java.util.Date((new java.util.Date()).getTime() + 30000000))
                    .signWith(secretKey).compact();
        }
        return ResponseEntity.ok().header("Authorization", "Bearer " + jwt).build();

    }*/

    public static void main(String[] args) {
//        List<String> letters = Arrays.asList("B", "A", "L", "A", " ", "A", "S", "H", "W", "A", "N", "T", "H");
//        letters.stream().collect(Collectors.groupingBy(l -> l))
//                .forEach((key, value) -> System.out.println(key.concat(": ").concat(String.valueOf(value.size()))));
        List<String> list = Arrays.stream("welcome".split("")).toList();
        System.out.println(list);
    }
}
