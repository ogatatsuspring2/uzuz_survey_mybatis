package uzuz_survey_mybatis.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uzuz_survey_mybatis.entity.Survey;
import uzuz_survey_mybatis.repository.SurveyMapper;
import uzuz_survey_mybatis.service.SurveyService;



@Service
@Transactional
public class SurveyServiceImpl implements SurveyService {
  
  private final SurveyMapper surveyMapper;
  
  public SurveyServiceImpl( SurveyMapper surveyMapper ) {
    this.surveyMapper = surveyMapper;
  }
  
  
  
  @Override
  public List<Survey> findAllSurvey() {
    return surveyMapper.selectAll();
  }

  
  
  @Override
  public boolean insertSurvey( Survey survey ) {
    if ( surveyMapper.insert( survey ) == 1 ) {
      return true;
    } else {
      return false;
    }
  }

}
