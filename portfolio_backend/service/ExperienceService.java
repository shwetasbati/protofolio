
package portfolio_backend.service;

import org.springframework.stereotype.Service;
import portfolio_backend.entity.Experience;
import portfolio_backend.repository.ExperienceRepository;

import java.util.List;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;

    public ExperienceService(ExperienceRepository experienceRepository) {
        this.experienceRepository = experienceRepository;
    }

    public List<Experience> getAllExperience() {
        return experienceRepository.findAll();
    }

    public Experience saveExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    public Experience updateExperience(Long id, Experience experience) {

        Experience existingExperience = experienceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        existingExperience.setJobTitle(experience.getJobTitle());
        existingExperience.setCompany(experience.getCompany());
        existingExperience.setLocation(experience.getLocation());
        existingExperience.setStartDate(experience.getStartDate());
        existingExperience.setEndDate(experience.getEndDate());
        existingExperience.setDescription(experience.getDescription());

        return experienceRepository.save(existingExperience);
    }

    public void deleteExperience(Long id) {

        if (!experienceRepository.existsById(id)) {
            throw new RuntimeException("Experience not found");
        }

        experienceRepository.deleteById(id);
    }
}