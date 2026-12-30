package com.example.organizer.rules;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class OrganizationRuleEngineImpl implements OrganizationRuleEngine {
    @Override
    public List<RuleMatch> evaluate(Path file) {
        List<RuleMatch> matches = new ArrayList<>();
        // Simple rule: move images to "Images" subfolder
        String fileName = file.getFileName().toString();
        int dot = fileName.lastIndexOf('.');
        String ext = (dot == -1) ? "" : fileName.substring(dot + 1).toLowerCase();
        if ("jpg".equals(ext) || "jpeg".equals(ext) || "png".equals(ext)) {
            matches.add(new RuleMatchImpl("ImageRule", file.getParent().resolve("Images")));
        }
        return matches;
    }

    private static class RuleMatchImpl implements RuleMatch {
        private final String ruleName;
        private final Path destination;
        RuleMatchImpl(String ruleName, Path destination) {
            this.ruleName = ruleName;
            this.destination = destination;
        }
        @Override public String getRuleName() { return ruleName; }
        @Override public Path getDestination() { return destination; }
    }
}
