
package portfolio_backend.controller;

import org.springframework.web.bind.annotation.*;
import portfolio_backend.entity.Education;
import portfolio_backend.service.EducationService;

import java.util.List;

@RestController
@RequestMapping("/api/education")
@CrossOrigin("*")
public class EducationController {

    private final EducationService educationService;

    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }

    @GetMapping
    public List<Education> getEducation() {
        return educationService.getAllEducation();
    }

    @PostMapping
    public Education createEducation(@RequestBody Education education) {
        return educationService.saveEducation(education);
    }

    @PutMapping("/{id}")
    public Education updateEducation(
            @PathVariable Long id,
            @RequestBody Education education) {

        return educationService.updateEducation(id, education);
    }

    @DeleteMapping("/{id}")
    public String deleteEducation(@PathVariable Long id) {

        educationService.deleteEducation(id);

        return "Education deleted successfully";
    }
}