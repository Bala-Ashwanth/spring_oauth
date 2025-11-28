package io.reflectoring.demo.controller;

import io.reflectoring.demo.model.Cards;
import io.reflectoring.demo.model.Customer;
import io.reflectoring.demo.repository.CardsRepository;
import io.reflectoring.demo.repository.CustomerRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class CardsController {

    private final CardsRepository cardsRepository;
    private final CustomerRepository customerRepository;


    public CardsController(CardsRepository cardsRepository, CustomerRepository customerRepository) {
        this.cardsRepository = cardsRepository;
        this.customerRepository = customerRepository;
    }

    @GetMapping("/myCards")
    public List<Cards> getCardDetails(@RequestParam String email) {
        Optional<Customer> customer = customerRepository.findByEmail(email);
        if (customer.isPresent()) {
            List<Cards> cards = cardsRepository.findByCustomerId(customer.get().getId());
            if (cards != null ) {
                return cards;
            }else {
                return null;
            }
        } else  {
            return null;
        }

    }

}
