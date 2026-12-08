package tn.f1.driver;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "engineer-service")
public interface EngineerClient {
    @GetMapping("/engineers/by-driver/{id}")
    Map<String, Object> byDriver(@PathVariable("id") Long id);
}