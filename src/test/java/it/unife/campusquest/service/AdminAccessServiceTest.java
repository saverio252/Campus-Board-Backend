package it.unife.campusquest.service;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

class AdminAccessServiceTest {
    @Test
    void bloccaChiaveErrata() {
        AdminAccessService service = new AdminAccessService();
        ReflectionTestUtils.setField(service, "configuredKey", "chiave-di-test");
        assertThrows(ResponseStatusException.class, () -> service.requireKey("errata"));
        assertDoesNotThrow(() -> service.requireKey("chiave-di-test"));
    }

    @Test
    void senzaConfigurazioneNonAccettaOperazioni() {
        AdminAccessService service = new AdminAccessService();
        ReflectionTestUtils.setField(service, "configuredKey", "");
        assertThrows(ResponseStatusException.class, () -> service.requireKey("qualunque"));
    }
}
