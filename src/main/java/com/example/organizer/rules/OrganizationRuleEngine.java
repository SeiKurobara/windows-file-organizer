package com.example.organizer.rules;

import java.nio.file.Path;
import java.util.List;

public interface OrganizationRuleEngine {
    List<RuleMatch> evaluate(Path file);

    interface RuleMatch {
        String getRuleName();
        Path getDestination();
    }
}
