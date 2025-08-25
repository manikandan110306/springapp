package com.examly.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptionDTO {
    private Long id;
    private String optionText;  // Changed from 'text' to match setter requirements
    private boolean isCorrect;  // Changed to match test requirements

    // Explicit getters and setters for fields that need special naming
    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }

    public boolean getIsCorrect() {
        return isCorrect;
    }

    public void setIsCorrect(boolean isCorrect) {
        this.isCorrect = isCorrect;
    }

    // Standard boolean getter (optional)
    public boolean isCorrect() {
        return isCorrect;
    }

    // Standard setter (optional)
    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }
}