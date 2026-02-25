package hr.java.spring.boot.HardwareCRUD.controller;

import hr.java.spring.boot.HardwareCRUD.dto.HardwareDTO;
import hr.java.spring.boot.HardwareCRUD.dto.HardwareRequestDTO;
import hr.java.spring.boot.HardwareCRUD.dto.NewHardwareResponseDTO;
import hr.java.spring.boot.HardwareCRUD.service.HardwareService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hardware") // http://localhost:8081/hardware
public class HardwareController {
    private HardwareService hardwareService;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping
    public List<HardwareDTO> getAllHardware() {
        return hardwareService.getAllHardware();
    }

    @GetMapping("/{uuid}")
    public HardwareDTO getHardwareByUUID(@PathVariable String uuid) {
        return hardwareService.getHardwareByUUID(uuid);
    }

    @PostMapping("/new") // http://localhost:8081/hardware/new
    public ResponseEntity<NewHardwareResponseDTO> addNewHardware(@Valid @RequestBody HardwareRequestDTO newHardware) {
        return new ResponseEntity<>(hardwareService.addNewHardware(newHardware),HttpStatus.CREATED);
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<Void> updateHardware(@PathVariable String uuid, @Valid @RequestBody HardwareRequestDTO updatedHardware) {
        if(!hardwareService.hardwareExists(uuid)) return ResponseEntity.notFound().build();
        hardwareService.updateHardware(uuid, updatedHardware);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteHardware(@PathVariable String uuid) {
        if(!hardwareService.hardwareExists(uuid)) return ResponseEntity.notFound().build();
        hardwareService.deleteHardware(uuid);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping("/brew-coffee")
//    public ResponseEntity<String> brewCoffee() {
//        return new ResponseEntity<>("I'm a teapot", HttpStatus.I_AM_A_TEAPOT);
//    }
}


