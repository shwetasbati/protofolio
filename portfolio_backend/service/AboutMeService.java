
package portfolio_backend.service;

import org.springframework.stereotype.Service;
import portfolio_backend.entity.AboutMe;
import portfolio_backend.repository.AboutMeRepository;

import java.util.List;

@Service
public class AboutMeService {

    private final AboutMeRepository aboutMeRepository;

    public AboutMeService(AboutMeRepository aboutMeRepository) {
        this.aboutMeRepository = aboutMeRepository;
    }

    public List<AboutMe> getAllAboutMe() {
        return aboutMeRepository.findAll();
    }

    public AboutMe saveAboutMe(AboutMe aboutMe) {
        return aboutMeRepository.save(aboutMe);
    }
    
    public AboutMe updateAboutMe(Long id, AboutMe aboutMe) {

    AboutMe existingAboutMe = aboutMeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("About Me not found"));

    existingAboutMe.setName(aboutMe.getName());
    existingAboutMe.setTitle(aboutMe.getTitle());
    existingAboutMe.setDescription(aboutMe.getDescription());
    existingAboutMe.setEmail(aboutMe.getEmail());
    existingAboutMe.setLocation(aboutMe.getLocation());
    existingAboutMe.setProfileImage(aboutMe.getProfileImage());
    existingAboutMe.setResumeLink(aboutMe.getResumeLink());

    return aboutMeRepository.save(existingAboutMe);
}

public void deleteAboutMe(Long id) {

    if (!aboutMeRepository.existsById(id)) {
        throw new RuntimeException("About Me not found");
    }

    aboutMeRepository.deleteById(id);
}
}