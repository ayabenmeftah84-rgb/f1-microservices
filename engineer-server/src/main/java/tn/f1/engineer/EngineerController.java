package tn.f1.engineer;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import feign.FeignException;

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

    @GetMapping("/engineers/team/{team}")
    public List<Engineer> byTeam(@PathVariable("team") String team) {
        List<Engineer> list = engineers.findByTeamIgnoreCase(team);
        if (list.isEmpty())
            throw new EngineerNotFoundException("Aucun ingénieur pour l'équipe " + team);
        return list;
    }

    @GetMapping("/engineers/{id}")
    public Engineer one(@PathVariable("id") String id) {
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
        if (id == null)
            throw new DriverUnavailableException("Cet ingénieur n'est pas rattaché à un pilote");
        try { return drivers.get(id); }
        catch (FeignException ex) {
            throw new DriverUnavailableException("Pilote " + id + " indisponible");
        }
    }
}