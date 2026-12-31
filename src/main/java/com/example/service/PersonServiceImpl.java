package com.example.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("personService")
@RequiredArgsConstructor
@Transactional
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public Boolean existsByIDNum(String idNum) {
        return this.personRepository.existsByIdNum(idNum);
    }

}
