package com.example.ribgen.service;

import com.example.ribgen.model.Client;
import com.example.ribgen.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

	@Autowired
	private ClientRepository clientRepository;

	// CREATE
	public Client createClient(Client client) {
		return clientRepository.save(client);
	}

	// READ - All clients
	public List<Client> getAllClients() {
		return clientRepository.findAll();
	}

	// READ - One client by ID
	public Client getClientById(Long id) {
		return clientRepository.findById(id).orElse(null);
	}

	// UPDATE
	public Client updateClient(Long id, Client updatedClient) {
		Client existingClient = clientRepository.findById(id).orElse(null);
		if (existingClient != null) {
			existingClient.setNom(updatedClient.getNom());
			existingClient.setPrenom(updatedClient.getPrenom());
			existingClient.setCin(updatedClient.getCin());
			existingClient.setEmail(updatedClient.getEmail());
			existingClient.setDateNaissance(updatedClient.getDateNaissance());
			return clientRepository.save(existingClient);
		} else {
			return null; // ou tu peux lancer une exception si tu préfères
		}
	}

	// DELETE
	public void deleteClient(Long id) {
		clientRepository.deleteById(id);
	}
}
