package com.gler.assignment.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

public record TextReplacedDto (
        String text
) {}