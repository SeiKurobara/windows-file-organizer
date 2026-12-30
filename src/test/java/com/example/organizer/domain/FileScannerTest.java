package com.example.organizer.service;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.assertj.core.api.Assertions.assertThat;

public class FileScannerTest {
    @Test
    void testScanEmptyDir() throws IOException {
        Path tmp = Files.createTempDirectory("scanTest");
        java.util.List<Path> files = new com.example.organizer.domain.FileScannerImpl().scan(tmp);
        assertThat(files).isEmpty();
        Files.delete(tmp);
    }
}
