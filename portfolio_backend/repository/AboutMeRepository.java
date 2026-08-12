
package portfolio_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import portfolio_backend.entity.AboutMe;

public interface AboutMeRepository extends JpaRepository<AboutMe, Long> {
}