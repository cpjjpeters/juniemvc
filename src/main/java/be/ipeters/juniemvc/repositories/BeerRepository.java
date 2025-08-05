package be.ipeters.juniemvc.repositories;

import be.ipeters.juniemvc.entities.Beer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeerRepository extends JpaRepository<Beer, Integer> {
}