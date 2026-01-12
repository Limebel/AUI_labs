package got.service;

import got.entity.House;
import got.entity.Person;
import got.repository.HouseRepository;
//import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HouseService {
    private final HouseRepository houseRepository;
    private final PersonService personService;

    public House save(House house) {
        return houseRepository.save(house);
    }

    public Optional<House> findById(UUID id) {
        return houseRepository.findById(id);
    }

    public House findByName(String name) {
        return houseRepository.findByName(name).orElse(null);
    }

    public List<House> findAll() {
        return houseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<House> findAllWithMembers() {
        List<House> houses = houseRepository.findAll();
        houses.forEach(house -> house.getMembers().size());
        return houses;
    }

    public void delete(House house) {
        houseRepository.delete(house);
    }

    @Transactional
    public boolean deleteById(UUID id) {
        Optional<House> houseOpt = findById(id);

        if (houseOpt.isPresent()) {
            delete(houseOpt.get());
            return true;
        }
        return false;
    }
}
