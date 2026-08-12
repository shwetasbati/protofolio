
package portfolio_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import portfolio_backend.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {

}