package flowershop.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import flowershop.entity.Client;
import flowershop.service.ClientService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/clients", produces = MediaType.APPLICATION_JSON_VALUE)
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public List<Client> list() {
        return clientService.findAll();
    }

    @GetMapping("/{id}")
    public Client get(@PathVariable Long id) {
        return clientService.getById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Client create(@RequestBody Map<String, String> body) {
        return clientService.create(
                body.get("fullName"),
                body.get("phone"),
                body.get("email"),
                body.get("address")
        );
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Client update(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return clientService.update(
                id,
                body.get("fullName"),
                body.get("phone"),
                body.get("email"),
                body.get("address")
        );
    }
}
