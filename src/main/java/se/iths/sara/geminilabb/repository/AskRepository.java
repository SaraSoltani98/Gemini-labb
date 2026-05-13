package se.iths.sara.geminilabb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.sara.geminilabb.model.Ask;

public interface AskRepository extends JpaRepository<Ask, Long> {
}