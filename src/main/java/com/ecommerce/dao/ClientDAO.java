package com.ecommerce.dao;

import com.ecommerce.model.Client;
import java.util.List;
import java.util.Optional;

public interface ClientDAO {
    Optional<Client> findById(int id);
    List<Client> findAll();
    Client save(Client client);
    boolean update(Client client);
    boolean delete(int id);
    Optional<Client> findByEmail(String email);
}
