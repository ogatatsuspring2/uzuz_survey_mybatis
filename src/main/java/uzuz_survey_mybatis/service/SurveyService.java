package uzuz_survey_mybatis.service;

import java.util.List;

import uzuz_survey_mybatis.entity.Survey;



public interface SurveyService {
  List<Survey> findAllSurvey();
  boolean insertSurvey( Survey survey );
}
