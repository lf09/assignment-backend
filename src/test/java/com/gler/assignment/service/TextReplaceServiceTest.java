package com.gler.assignment.service;

import com.gler.assignment.exception.TextReplacedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextReplaceServiceTest {

    TextReplaceService textReplaceService = new TextReplaceService();

    @Test
    void replacementTextLessThenTwoChars() {
        assertThrows(TextReplacedException.class, () -> textReplaceService.replacementText("a"));
    }

    @Test
    void replacementTextLessThenTwoChars2() {
        assertThrows(TextReplacedException.class, () -> textReplaceService.replacementText(""));
    }

    @Test
    void replacementTextEquelTwoChars() {
        assertEquals("ab", textReplaceService.replacementText("ab"));
    }

    @Test
    void replacementTextMoreThenTwoChars() {
        assertEquals("*lephan$", textReplaceService.replacementText("elephant"));
        assertEquals("*om$", textReplaceService.replacementText("home"));
        assertEquals("*bc#20xy$", textReplaceService.replacementText("abc#20xyz"));
        assertEquals("*b$", textReplaceService.replacementText("abc"));
        assertEquals("*estingCodeAssignmentProjec$", textReplaceService.replacementText("TestingCodeAssignmentProject"));
        assertEquals("*y Test Projec$", textReplaceService.replacementText("My Test Project"));
    }
}