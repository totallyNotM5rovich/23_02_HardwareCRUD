package hr.java.spring.boot.HardwareCRUD.repository;

import hr.java.spring.boot.HardwareCRUD.domain.Hardware;

import java.util.List;

public interface HardwareRepository {
    List<Hardware> getAllHardware();

    Hardware getHardwareByUUID(String uuid);

    String addNewHardware(Hardware newHardware);

    void updateHardware(String uuid, Hardware updatedHardware);

    void deleteHardware(String uuid);

    boolean hardwareExists(String uuid);
}
