package com.example.ribgen.controller;

import com.example.ribgen.model.Client;
import com.example.ribgen.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

	@Autowired
	private ClientService clientService;

	// ✅ CREATE - Ajouter un nouveau client
	@PostMapping
	public Client createClient(@RequestBody Client client) {
		return clientService.createClient(client);
	}

	// ✅ READ - Obtenir la liste de tous les clients
	@GetMapping
	public List<Client> getAllClients() {
		return clientService.getAllClients();
	}

	// ✅ READ - Obtenir un client par son ID
	@GetMapping("/{id}")
	public Client getClientById(@PathVariable Long id) {
		return clientService.getClientById(id);
	}

	// ✅ UPDATE - Modifier un client existant
	@PutMapping("/{id}")
	public Client updateClient(@PathVariable Long id, @RequestBody Client updatedClient) {
		return clientService.updateClient(id, updatedClient);
	}

	// ✅ DELETE - Supprimer un client
	@DeleteMapping("/{id}")
	public void deleteClient(@PathVariable Long id) {
		clientService.deleteClient(id);
	}
}
