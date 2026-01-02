package com.amigoscode;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {

    private SoftwareEngineerRepository softwareEngineerRepository;
    private AiService aiService;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository,AiService aiService) {
        this.softwareEngineerRepository = softwareEngineerRepository;
        this.aiService = aiService;
    }

    public List<SoftwareEngineer> getSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public void addNewSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        String prompt = """
Based on the programming tech stack %s that %s has given,
provide a full learning path and recommendations for this person.
""".formatted(
                softwareEngineer.getTechStack(),
                softwareEngineer.getName()
        );
           String chatRes = aiService.chat(prompt);
        softwareEngineer.setLearningPathRecommendations(chatRes);
        softwareEngineerRepository.save(softwareEngineer);
    }

    public SoftwareEngineer getSoftwareEngineerById(Integer id) {
        return softwareEngineerRepository.findById(id).orElseThrow(() -> new IllegalStateException("Wrong"));
    }

    public void deleteSoftwareEngineerById(Integer id) {
        softwareEngineerRepository.deleteById(id);
    }

    public void updateEngineerById(Integer id, SoftwareEngineer softwareEngineer) {
        SoftwareEngineer softwareEngineerWanted;
        softwareEngineerWanted = softwareEngineerRepository.findById(id).orElseThrow(() -> new IllegalStateException("Cant do that sorry ❌"));
        softwareEngineerWanted.setName(softwareEngineer.getName());
        softwareEngineerWanted.setTechStack(softwareEngineer.getTechStack());
        softwareEngineerRepository.save(softwareEngineerWanted);
    }
}
