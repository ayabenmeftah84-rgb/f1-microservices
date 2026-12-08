package tn.f1.driver;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/drivers")
public class DriverController {
    private final DriverRepository repo;
    private final EngineerClient engineers;

    public DriverController(DriverRepository repo, EngineerClient engineers) {
        this.repo = repo;
        this.engineers = engineers;
    }

    @GetMapping
    public List<Driver> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Driver one(@PathVariable Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new DriverNotFoundException("Pilote introuvable : " + id));
    }

    @PostMapping
    public Driver add(@RequestBody Driver d) {
        if (repo.existsByCarNumber(d.getCarNumber()))
            throw new DuplicateCarNumberException("Numéro déjà pris");
        return repo.save(new Driver(d.getName(), d.getCarNumber(), d.getTeam()));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.delete(one(id)); }

    @GetMapping("/{id}/engineer")
    public Map<String, Object> engineer(@PathVariable Long id) {
        one(id);
        return engineers.byDriver(id);
    }
}