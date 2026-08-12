
package portfolio_backend.controller;

import org.springframework.web.bind.annotation.*;
import portfolio_backend.entity.AboutMe;
import portfolio_backend.service.AboutMeService;

import java.util.List;

@RestController
@RequestMapping("/api/about")
@CrossOrigin("*")
public class AboutMeController {

    private final AboutMeService aboutMeService;

    public AboutMeController(AboutMeService aboutMeService) {
        this.aboutMeService = aboutMeService;
    }

    @GetMapping
    public List<AboutMe> getAboutMe() {
        return aboutMeService.getAllAboutMe();
    }

    @PostMapping
    public AboutMe createAboutMe(@RequestBody AboutMe aboutMe) {
        return aboutMeService.saveAboutMe(aboutMe);
    }
    @PutMapping("/{id}")
public AboutMe updateAboutMe(@PathVariable Long id, @RequestBody AboutMe aboutMe) {
    return aboutMeService.updateAboutMe(id, aboutMe);
}

@DeleteMapping("/{id}")
public String deleteAboutMe(@PathVariable Long id) {
    aboutMeService.deleteAboutMe(id);
    return "About Me deleted successfully";
}
}