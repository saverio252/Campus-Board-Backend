package it.unife.campusquest.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GamificationRulesTest {

    @Test
    void levelChangesAtTheExpectedPoints() {
        assertEquals("Starter", GamificationRules.levelFor(0));
        assertEquals("Explorer", GamificationRules.levelFor(30));
        assertEquals("Campus Hero", GamificationRules.levelFor(60));
    }
}
