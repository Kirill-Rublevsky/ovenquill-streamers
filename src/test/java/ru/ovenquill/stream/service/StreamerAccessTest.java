package ru.ovenquill.stream.service;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static ru.ovenquill.stream.service.PermissionService.isStreamer;

class StreamerAccessTest {
    @Test void additionalGroupGrantsAccess() {
        assertTrue(isStreamer(Stream.of("default", "streamer")));
    }

    @Test void removalEndsAccess() {
        assertFalse(isStreamer(Stream.of("default", "admin")));
        assertFalse(isStreamer(Stream.empty()));
    }

    @Test void onlyExactGroupMatches() {
        assertFalse(isStreamer(Stream.of("streamer_plus", "ovenquill.stream.official", "*")));
        assertTrue(isStreamer(Stream.of("Streamer")));
    }
}
