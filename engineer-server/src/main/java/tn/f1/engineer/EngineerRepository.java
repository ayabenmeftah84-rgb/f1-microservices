// EngineerRepository.java
package tn.f1.engineer;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface EngineerRepository extends MongoRepository<Engineer, String> {
    Optional<Engineer> findByDriverId(Long driverId);
}