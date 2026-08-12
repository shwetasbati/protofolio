
package portfolio_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import portfolio_backend.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}