package com.ecommerce.service;

import com.ecommerce.dao.ClientDAO;
import com.ecommerce.dao.impl.ClientDAOImpl;
import com.ecommerce.model.Client;

import java.util.List;
import java.util.Optional;

public class ClientService {
    private final ClientDAO clientDAO;

    public ClientService() {
        this.clientDAO = new ClientDAOImpl();
    }

    public ClientService(ClientDAO clientDAO) {
        this.clientDAO = clientDAO;
    }

    public Optional<Client> getClientById(int id) {
        return clientDAO.findById(id);
    }

    public List<Client> getAllClients() {
        return clientDAO.findAll();
    }

    public Client createClient(Client client) {
        return clientDAO.save(client);
    }

    public boolean updateClient(Client client) {
        return clientDAO.update(client);
    }

    public boolean deleteClient(int id) {
        return clientDAO.delete(id);
    }

    public Optional<Client> getClientByEmail(String email) {
        return clientDAO.findByEmail(email);
    }
}
