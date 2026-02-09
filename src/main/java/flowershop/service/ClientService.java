package flowershop.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import flowershop.entity.Client;
import flowershop.repository.ClientRepository;

import java.util.List;

@Service
public class ClientService {

    private static final Logger log = LoggerFactory.getLogger(ClientService.class);

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Client getById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Клиент не найден: id=" + id));
    }

    @Transactional
    public Client create(String fullName, String phone, String email, String address) {
        Client c = new Client();
        c.setFullName(fullName);
        c.setPhone(phone);
        c.setEmail(email);
        c.setAddress(address);
        c = clientRepository.save(c);
        log.info("Создан клиент: id={}", c.getId());
        return c;
    }

    @Transactional
    public Client update(Long id, String fullName, String phone, String email, String address) {
        Client c = getById(id);
        c.setFullName(fullName);
        c.setPhone(phone);
        c.setEmail(email);
        c.setAddress(address);
        c = clientRepository.save(c);
        log.info("Обновлён клиент: id={}", id);
        return c;
    }
}
