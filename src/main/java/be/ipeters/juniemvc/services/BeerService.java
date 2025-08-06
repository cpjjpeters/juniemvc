package be.ipeters.juniemvc.services;

import be.ipeters.juniemvc.entities.Beer;

import java.util.List;
import java.util.Optional;

public interface BeerService {
    List<Beer> getAllBeers();
    Optional<Beer> getBeerById(Integer id);
    Beer saveBeer(Beer beer);
}