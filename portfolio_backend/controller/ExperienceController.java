
package portfolio_backend.controller;

import org.springframework.web.bind.annotation.*;
import portfolio_backend.entity.Experience;
import portfolio_backend.service.ExperienceService;

import java.util.List;

@RestController
@RequestMapping("/api/experience")
@CrossOrigin("*")
public class ExperienceController {

    private final ExperienceService experienceService;

    public ExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping
    public List<Experience> getExperience() {
        return experienceService.getAllExperience();
    }

    @PostMapping
    public Experience createExperience(@RequestBody Experience experience) {
        return experienceService.saveExperience(experience);
    }

    @PutMapping("/{id}")
    public Experience updateExperience(
            @PathVariable Long id,
            @RequestBody Experience experience) {

        return experienceService.updateExperience(id, experience);
    }

    @DeleteMapping("/{id}")
    public String deleteExperience(@PathVariable Long id) {

        experienceService.deleteExperience(id);

        return "Experience deleted successfully";
    }
}