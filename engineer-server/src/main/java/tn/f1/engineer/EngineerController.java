package tn.f1.engineer;

import feign.FeignException;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class EngineerController {
    private final EngineerRepository engineers;
    private final StrategyRepository strategies;
    private final DriverClient drivers;

    public EngineerController(EngineerRepository e, StrategyRepository s, DriverClient d) {
        engineers = e;
        strategies = s;
        drivers = d;
    }

    @GetMapping("/engineers")
    public List<Engineer> all() { return engineers.findAll(); }

    @GetMapping("/engineers/{id}")
    public Engineer one(@PathVariable String id) {
        return engineers.findById(id)
            .orElseThrow(() -> new EngineerNotFoundException("Ingénieur introuvable : " + id));
    }

    @GetMapping("/engineers/by-driver/{id}")
    public Engineer byDriver(@PathVariable Long id) {
        return engineers.findByDriverId(id)
            .orElseThrow(() -> new EngineerNotFoundException("Aucun ingénieur"));
    }

    @GetMapping("/engineers/{id}/driver")
    public DriverDto driver(@PathVariable String id) { return fetch(one(id).driverId()); }

    @GetMapping("/strategies")
    public List<Strategy> list() { return strategies.findAll(); }

    @PostMapping("/strategies")
    public Strategy create(@RequestBody Strategy s) {
        Engineer e = one(s.engineerId());
        DriverDto d = fetch(e.driverId());
        return strategies.save(new Strategy(null, e.id(), d.id(), s.circuit(), s.pitLaps()));
    }

    private DriverDto fetch(Long id) {
        try { return drivers.get(id); }
        catch (FeignException ex) {
            throw new DriverUnavailableException("Pilote " + id + " indisponible");
        }
    }
}