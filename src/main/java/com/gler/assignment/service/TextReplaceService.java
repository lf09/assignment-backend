package com.gler.assignment.service;

import com.gler.assignment.exception.TextReplacedException;
import org.springframework.stereotype.Service;

@Service
public class TextReplaceService {

    public String replacementText(final String text) throws TextReplacedException {
        final int DEFAULT_LENGTH_TO_REPLAMENT = 2;

        if (text.length() == DEFAULT_LENGTH_TO_REPLAMENT) {
            return text;
        }

        if (text.length() < DEFAULT_LENGTH_TO_REPLAMENT) {
            throw new TextReplacedException("Error to replace this length text!");
        }

        StringBuilder textReplaced = new StringBuilder();
        textReplaced.append(text);
        textReplaced.setCharAt(0, '*');
        textReplaced.setCharAt(text.length() - 1, '$');

        return textReplaced.toString();
    }
}
