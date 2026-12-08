package tn.f1.engineer;
import java.util.List;
public record Strategy(String id, String engineerId, Long driverId, String circuit, List<Integer> pitLaps) {}