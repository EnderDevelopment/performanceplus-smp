package com.example.smpqol;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ModLog {
    public static final Logger LOGGER = LoggerFactory.getLogger("smpqol");

    private ModLog() {
    }

    public static void warn(String message) {
        LOGGER.warn("[SMP QoL] {}", message);
    }
}
