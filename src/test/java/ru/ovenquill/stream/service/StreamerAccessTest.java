package ru.ovenquill.stream.service;

import org.junit.jupiter.api.Test;
import static net.luckperms.api.util.Tristate.*;
import static org.junit.jupiter.api.Assertions.*;
import static ru.ovenquill.stream.service.PermissionService.officialAccess;

class StreamerAccessTest {
    @Test void groupGrantAndRemoval() {
        assertTrue(officialAccess("", UNDEFINED, () -> true));
        assertFalse(officialAccess("", UNDEFINED, () -> false));
    }

    @Test void explicitDecisionHasPriority() {
        assertFalse(officialAccess(StreamService.OFFICIAL_PERMISSION, FALSE, () -> true));
        assertTrue(officialAccess(StreamService.OFFICIAL_PERMISSION, TRUE, () -> false));
    }

    @Test void wildcardAloneIsNotStreamerStatus() {
        assertFalse(officialAccess("*", TRUE, () -> false));
        assertTrue(officialAccess("*", TRUE, () -> true));
    }
}
