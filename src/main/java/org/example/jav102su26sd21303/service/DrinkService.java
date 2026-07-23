package org.example.jav102su26sd21303.service;

import lombok.RequiredArgsConstructor;
import org.example.jav102su26sd21303.entity.Drink;
import org.example.jav102su26sd21303.repository.DrinkRepository;

import java.util.List;

@RequiredArgsConstructor
public class DrinkService {

    private final DrinkRepository drinkRepository;


    public List<Drink> getAll() {

        return drinkRepository.getAll();
    }
}
