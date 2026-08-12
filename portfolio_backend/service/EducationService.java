
package portfolio_backend.service;

import org.springframework.stereotype.Service;
import portfolio_backend.entity.Education;
import portfolio_backend.repository.EducationRepository;

import java.util.List;

@Service
public class EducationService {

    private final EducationRepository educationRepository;

    public EducationService(EducationRepository educationRepository) {
        this.educationRepository = educationRepository;
    }

    public List<Education> getAllEducation() {
        return educationRepository.findAll();
    }

    public Education saveEducation(Education education) {
        return educationRepository.save(education);
    }

    public Education updateEducation(Long id, Education education) {

        Education existingEducation = educationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        existingEducation.setDegree(education.getDegree());
        existingEducation.setInstitution(education.getInstitution());
        existingEducation.setField(education.getField());
        existingEducation.setStartYear(education.getStartYear());
        existingEducation.setEndYear(education.getEndYear());
        existingEducation.setDescription(education.getDescription());

        return educationRepository.save(existingEducation);
    }

    public void deleteEducation(Long id) {

        if (!educationRepository.existsById(id)) {
            throw new RuntimeException("Education not found");
        }

        educationRepository.deleteById(id);
    }
}