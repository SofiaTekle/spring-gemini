package se.iths.sofia.springgemini.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.sofia.springgemini.entity.QuestionAnswer;

public interface QuestionAnswerRepository extends JpaRepository<QuestionAnswer, Long> {


}
