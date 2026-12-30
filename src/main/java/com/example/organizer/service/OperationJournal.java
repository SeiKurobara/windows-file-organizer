package com.example.organizer.service;

import java.nio.file.Path;

public interface OperationJournal {
    void record(Operation op);

    class Operation {
        private final String id;
        private final Path source;
        private final Path destination;
        private final String rule;
        // getters omitted
    }
}
