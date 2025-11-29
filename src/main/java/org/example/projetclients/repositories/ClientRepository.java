package org.example.projetclients.repositories;

import org.example.projetclients.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    public List<Client> findClientByNomContains(String name);

}
