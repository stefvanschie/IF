package com.github.stefvanschie.inventoryframework.pane;

import com.github.stefvanschie.inventoryframework.pane.util.Pattern;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PaneTest {

    @Test
    void testNegativeRotations() {
        Rotatable[] panes = new Rotatable[] {
            new StaticPane(2, 2),
            new OutlinePane(2, 2),
            new PatternPane(2, 2, new Pattern("ab", "cd"))
        };

        for (Rotatable pane : panes) {
            pane.setRotation(-90);
            assertEquals(270, pane.getRotation());
            pane.setRotation(-540);
            assertEquals(180, pane.getRotation());
            pane.setRotation(450);
            assertEquals(90, pane.getRotation());
            assertThrows(IllegalArgumentException.class, () -> pane.setRotation(-45));
        }
    }

    @Test
    void testPriorityIsGreaterThan() {
        assertTrue(Pane.Priority.MONITOR.isGreaterThan(Pane.Priority.HIGH));
        assertFalse(Pane.Priority.NORMAL.isGreaterThan(Pane.Priority.MONITOR));
    }

    @Test
    void testPriorityIsLessThan() {
        assertTrue(Pane.Priority.HIGHEST.isLessThan(Pane.Priority.MONITOR));
        assertFalse(Pane.Priority.NORMAL.isLessThan(Pane.Priority.LOWEST));
    }
}
