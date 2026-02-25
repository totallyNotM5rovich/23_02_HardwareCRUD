package hr.java.spring.boot.HardwareCRUD.service;

import hr.java.spring.boot.HardwareCRUD.dto.HardwareDTO;
import hr.java.spring.boot.HardwareCRUD.dto.HardwareRequestDTO;
import hr.java.spring.boot.HardwareCRUD.dto.NewHardwareResponseDTO;

import java.util.List;

public interface HardwareService {
    List<HardwareDTO> getAllHardware();

    HardwareDTO getHardwareByUUID(String uuid);

    NewHardwareResponseDTO addNewHardware(HardwareRequestDTO newHardware);

    void updateHardware(String uuid, HardwareRequestDTO updatedHardware);

    void deleteHardware(String uuid);

    boolean hardwareExists(String uuid);
}
