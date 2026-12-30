package com.example.organizer.service;

import com.example.organizer.domain.FileScanner;
import com.example.organizer.domain.FileScannerImpl;
import com.example.organizer.domain.FileClassifier;
import com.example.organizer.domain.FileClassifierImpl;
import com.example.organizer.rules.OrganizationRuleEngine;
import com.example.organizer.rules.OrganizationRuleEngineImpl;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class OrganizationControllerImpl implements OrganizationController {
    private final FileScanner scanner = new FileScannerImpl();
    private final FileClassifier classifier = new FileClassifierImpl();
    private final OrganizationRuleEngine ruleEngine = new OrganizationRuleEngineImpl();

    @Override
    public void organize(Path root, java.util.function.Consumer<String> log) {
        try {
            List<Path> files = scanner.scan(root);
            for (Path file : files) {
                Map<String, String> attrs = classifier.classify(file);
                log.accept("Classified " + file + " as " + attrs.get("category"));
                List<OrganizationRuleEngine.RuleMatch> matches = ruleEngine.evaluate(file);
                for (OrganizationRuleEngine.RuleMatch m : matches) {
                    log.accept("Rule " + m.getRuleName() + " will move to " + m.getDestination());
                    // actual move logic omitted for brevity
                }
            }
        } catch (IOException e) {
            log.accept("Error organizing: " + e.getMessage());
        }
    }
}
