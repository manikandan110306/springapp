package com.examly.springapp.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerDTO {
    private Long questionId;
    private Long selectedOptionId; // ID of selected option
    private boolean correct;
}
