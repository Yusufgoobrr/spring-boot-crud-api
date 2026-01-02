package com.amigoscode;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/Software-Engineers")
public class SoftwareEngineerController {
    SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return softwareEngineerService.getSoftwareEngineers();
    }
    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable Integer id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }
@PostMapping
    public void postEngineers(@RequestBody SoftwareEngineer softwareEngineer){
        softwareEngineerService.addNewSoftwareEngineer(softwareEngineer);
}
    @DeleteMapping("{id}")
        public void deleteEngineerById(@PathVariable Integer id){
        softwareEngineerService.deleteSoftwareEngineerById(id);
    }  @PutMapping("{id}")
        public void updateEngineerById(@PathVariable Integer id,@RequestBody
                                                  SoftwareEngineer softwareEngineer){
        softwareEngineerService.updateEngineerById(id,softwareEngineer);
    }

}
