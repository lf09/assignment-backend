package com.gler.assignment.controller.v1;

import com.gler.assignment.dto.TextReplacedDto;
import com.gler.assignment.exception.TextReplacedException;
import com.gler.assignment.service.TextReplaceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class TextReplaceController {

    private final TextReplaceService textReplaceService;

    public TextReplaceController(TextReplaceService textReplaceService) {
        this.textReplaceService = textReplaceService;
    }

    @RequestMapping("/replace")
    @GetMapping
    public ResponseEntity<TextReplacedDto> getTextReplaced(@RequestParam final String text) throws TextReplacedException {
        TextReplacedDto textReplacedDto = new TextReplacedDto(textReplaceService.replacementText(text));

        if (text.equals(textReplacedDto.text())) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.ok().body(textReplacedDto);
    }

}
