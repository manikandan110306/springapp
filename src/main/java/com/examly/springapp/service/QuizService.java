package com.examly.springapp.service;

import com.examly.springapp.dto.QuizDTO;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Quiz;
import com.examly.springapp.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizService {
    private final QuizRepository quizRepository;

    // public QuizDTO createQuiz(QuizDTO quizDTO) {
    //     Quiz quiz = Quiz.builder()
    //             .title(quizDTO.getTitle())
    //             .description(quizDTO.getDescription())
    //             .timeLimit(quizDTO.getTimeLimit())
    //             .build();
        
    //     Quiz savedQuiz = quizRepository.save(quiz);
    //     return convertToDTO(savedQuiz);
    // }

    public QuizDTO createQuiz(QuizDTO quizDTO) {
    Quiz quiz = Quiz.builder()
            .title(quizDTO.getTitle())
            .description(quizDTO.getDescription())
            .timeLimit(quizDTO.getTimeLimit())
            .createdAt(LocalDateTime.now())   // 🔹 explicitly set here
            .build();

    Quiz savedQuiz = quizRepository.save(quiz);
    return convertToDTO(savedQuiz);
}


    public List<QuizDTO> getAllQuizzes() {
        return quizRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public QuizDTO getQuizById(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
        return convertToDTO(quiz);
    }

    // private QuizDTO convertToDTO(Quiz quiz) {
    //     return QuizDTO.builder()
    //             .id(quiz.getId())
    //             .title(quiz.getTitle())
    //             .description(quiz.getDescription())
    //             .timeLimit(quiz.getTimeLimit())
    //             .createdAt(quiz.getCreatedAt())
    //             .build();
    // }
    private QuizDTO convertToDTO(Quiz quiz) {
    return QuizDTO.builder()
            .id(quiz.getId())
            .title(quiz.getTitle())
            .description(quiz.getDescription())
            .timeLimit(quiz.getTimeLimit())
            .createdAt(quiz.getCreatedAt())
            // convert questions and attempts if DTOs are available
            .build();
}

}